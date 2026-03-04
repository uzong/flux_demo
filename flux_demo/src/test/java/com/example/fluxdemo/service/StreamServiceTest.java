package com.example.fluxdemo.service;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.time.Duration;

class StreamServiceTest {

    private final StreamService streamService = new StreamService();

    @Test
    void testGenerateMessages() {
        Flux<String> messages = streamService.generateMessages();
        
        StepVerifier.create(messages)
                .expectNext("Hello")
                .expectNext("World")
                .expectNext("Flux")
                .expectNext("Streaming")
                .expectNext("Demo")
                .verifyComplete();
    }

    @Test
    void testGenerateNumbers() {
        Flux<Integer> numbers = streamService.generateNumbers();
        
        StepVerifier.create(numbers)
                .expectNext(1)
                .expectNext(2)
                .expectNext(3)
                .expectNext(4)
                .expectNext(5)
                .expectNext(6)
                .expectNext(7)
                .expectNext(8)
                .expectNext(9)
                .expectNext(10)
                .verifyComplete();
    }

    @Test
    void testGenerateEvents() {
        Flux<String> events = streamService.generateEvents();
        
        StepVerifier.create(events)
                .expectNextCount(5)
                .verifyComplete();
    }
}
