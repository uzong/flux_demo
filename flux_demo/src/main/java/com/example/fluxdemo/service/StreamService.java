package com.example.fluxdemo.service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class StreamService {

    private final AtomicInteger numberCounter = new AtomicInteger(0);

    public Flux<String> generateMessages() {
        return Flux.just("Hello", "World", "Flux", "Streaming", "Demo")
                .delayElements(Duration.ofSeconds(1));
    }

    public Flux<Integer> generateNumbers() {
        return Flux.interval(Duration.ofSeconds(1))
                .map(i -> numberCounter.incrementAndGet())
                .take(10);
    }

    public Flux<String> generateEvents() {
        return Flux.interval(Duration.ofSeconds(2))
                .map(i -> "Event at: " + java.time.LocalDateTime.now())
                .take(5);
    }
}
