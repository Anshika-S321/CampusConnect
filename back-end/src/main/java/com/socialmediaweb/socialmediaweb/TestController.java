package com.socialmediaweb.socialmediaweb;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/")
    public String hello() {
        System.out.println("🚀 Endpoint hit!");
        return "Hello from backend!";
    }
}
