package com.example.exemplo1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String olaMundo(){
        return "Hello World esse é meu controller";

    }
}
