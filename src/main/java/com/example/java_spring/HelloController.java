package com.example.java_spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hi() {
        return "This is home";
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Java Spring - Jenkins";
    }
}
