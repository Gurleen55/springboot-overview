package com.example.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    @GetMapping("/")
    public String sayHello() {
        return "Hello World!";
    }

    @GetMapping("/fun")
    public String sayFun() {
        return "Fun!";
    }

    @GetMapping("/get-rest")
    public String getRest() {
        return "Take some rest!";
    }
}
