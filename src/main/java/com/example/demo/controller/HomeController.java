package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String greet() {
        return "Hello! My name is Amaan — Employee Directory API is running.\n\n"
             + "Available Endpoints:\n"
             + "  GET    /employees          → View all employees\n"
             + "  GET    /employee/{id}      → Search employee by ID\n"
             + "  POST   /employee           → Add new employee\n"
             + "  PUT    /employee/{id}      → Update employee\n"
             + "  DELETE /employee/{id}      → Delete employee\n";
    }
}
