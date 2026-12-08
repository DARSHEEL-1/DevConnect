package com.devconnect.DevConnect.controller;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/health")

    public String health() {
        return "DevConnect Backend is live and healthy!";
    }
    @GetMapping ("/api/v1/status")
    public Map<String, Object> status() {
    Map<String, Object> response = new HashMap<>();
    response.put("Service", "DevConnect");
    response.put("status", "running");
    response.put("version", "1.0.0");
    response.put("Timestamp", LocalDateTime.now().toString());   
    return response;
    }
}
