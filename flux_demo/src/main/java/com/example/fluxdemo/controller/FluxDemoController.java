package com.example.fluxdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;

@RestController
public class FluxDemoController {

    @GetMapping("/flux/basic")
    public Flux<String> basicFlux() {
        return Flux.just("A", "B", "C", "D", "E")
                .delayElements(Duration.ofMillis(500));
    }

    @GetMapping("/flux/range")
    public Flux<Integer> rangeFlux() {
        return Flux.range(1, 10)
                .delayElements(Duration.ofMillis(300));
    }

    @GetMapping("/flux/interval")
    public Flux<Long> intervalFlux() {
        return Flux.interval(Duration.ofSeconds(1))
                .take(5);
    }
}
