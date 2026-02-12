package com.example.springtemplate.controller;

import com.example.springtemplate.model.GreetingDto;
import com.example.springtemplate.services.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("api/v1/greeting")
    public GreetingDto getGreeting() {
        return greetingService.getGreeting();
    }
}
