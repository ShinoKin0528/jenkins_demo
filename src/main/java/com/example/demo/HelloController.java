package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return getMessage();
    }

    public String getMessage() {
        // わざとタイポ（Bug）を仕込んでおく！
        // 正しくは "Hello, Jenkins!"
        return "Hell, Jenkins!";
    }
}