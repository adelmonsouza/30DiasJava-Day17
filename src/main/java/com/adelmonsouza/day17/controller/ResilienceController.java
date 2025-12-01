package com.adelmonsouza.day17.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/resilience")
public class ResilienceController {

    @GetMapping("/circuit-breaker")
    @CircuitBreaker(name = "example", fallbackMethod = "circuitBreakerFallback")
    public ResponseEntity<Map<String, String>> circuitBreaker() {
        if (Math.random() > 0.7) {
            throw new RuntimeException("Service unavailable");
        }
        return ResponseEntity.ok(Map.of("status", "success", "message", "Circuit breaker working"));
    }

    @GetMapping("/retry")
    @Retry(name = "example")
    public ResponseEntity<Map<String, String>> retry() {
        if (Math.random() > 0.5) {
            throw new RuntimeException("Temporary failure");
        }
        return ResponseEntity.ok(Map.of("status", "success", "message", "Retry successful"));
    }

    @GetMapping("/timeout")
    @TimeLimiter(name = "example")
    public CompletableFuture<ResponseEntity<Map<String, String>>> timeout() {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return ResponseEntity.ok(Map.of("status", "success", "message", "Timeout handled"));
        });
    }

    @GetMapping("/rate-limit")
    @RateLimiter(name = "example")
    public ResponseEntity<Map<String, String>> rateLimit() {
        return ResponseEntity.ok(Map.of("status", "success", "message", "Rate limited operation"));
    }

    public ResponseEntity<Map<String, String>> circuitBreakerFallback(Exception e) {
        return ResponseEntity.ok(Map.of("status", "fallback", "message", "Circuit breaker activated"));
    }
}
