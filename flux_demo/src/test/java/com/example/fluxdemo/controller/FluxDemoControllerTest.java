package com.example.fluxdemo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FluxDemoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void testBasicFlux() {
        webTestClient.get()
                .uri("/flux/basic")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(String.class)
                .hasSize(5)
                .contains("A", "B", "C", "D", "E");
    }

    @Test
    void testRangeFlux() {
        webTestClient.get()
                .uri("/flux/range")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Integer.class)
                .hasSize(10)
                .contains(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    }

    @Test
    void testIntervalFlux() {
        webTestClient.get()
                .uri("/flux/interval")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Long.class)
                .hasSize(5)
                .contains(0L, 1L, 2L, 3L, 4L);
    }
}
