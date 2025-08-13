package com.example.employee_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Value("${server.port}")
    private int port;

    @GetMapping("/test-port")
    public String getPort() {
        return "employee Service running on port: " + port;
    }
}