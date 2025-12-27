package com.dhruv.todo_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    // Simple health check endpoint
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}

// basic health check endpoint
