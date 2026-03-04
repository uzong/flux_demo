package com.example.fluxdemo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ServerSentEventsControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void testNotifications() {
        webTestClient.get()
                .uri("/sse/notifications")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("text/event-stream")
                .expectBodyList(String.class)
                .hasSize(5);
    }

    @Test
    void testCountdown() {
        webTestClient.get()
                .uri("/sse/countdown")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("text/event-stream")
                .expectBodyList(String.class)
                .hasSize(10);
    }
}
