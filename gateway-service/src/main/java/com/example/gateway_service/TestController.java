package com.example.gateway_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Value("${server.port}")
    private int port;

    @GetMapping("/test-port")
    public String getPort() {
        return "gate-way Service running on port: " + port;
    }
}