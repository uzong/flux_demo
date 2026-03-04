package com.example.fluxdemo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StreamControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void testStreamMessages() {
        webTestClient.get()
                .uri("/stream/messages")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("text/event-stream;charset=UTF-8")
                .expectBodyList(String.class)
                .hasSize(5);
    }

    @Test
    void testStreamNumbers() {
        webTestClient.get()
                .uri("/stream/numbers")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("text/event-stream;charset=UTF-8")
                .expectBodyList(Integer.class)
                .hasSize(10);
    }

    @Test
    void testStreamEvents() {
        webTestClient.get()
                .uri("/stream/events")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("text/event-stream;charset=UTF-8")
                .expectBodyList(String.class)
                .hasSize(5);
    }
}
