package com.example.fluxdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.LocalDateTime;

@RestController
public class ServerSentEventsController {

    @GetMapping(value = "/sse/notifications", produces = "text/event-stream")
    public Flux<String> notifications() {
        return Flux.interval(Duration.ofSeconds(2))
                .map(i -> "data: Notification " + i + " at " + LocalDateTime.now() + "\n\n");
    }

    @GetMapping(value = "/sse/countdown", produces = "text/event-stream")
    public Flux<String> countdown() {
        return Flux.range(1, 10)
                .map(i -> "data: Count: " + (10 - i) + "\n\n")
                .delayElements(Duration.ofSeconds(1));
    }
}
