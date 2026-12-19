package com.example.demo;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    @GetMapping("/")
    public String home() {
        return "Spring Boot application is running! Try /welcome or /api/hello/Akash";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot World!";
    }

    @GetMapping("/api/hello/{name}")
    public Map<String, String> hello(@PathVariable String name) {
        return Map.of("message", "Hello, " + name + "!", "application", "Spring Boot Demo");
    }
}
