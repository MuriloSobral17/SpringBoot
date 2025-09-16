package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.HelloWorldService;

@RestController
@RequestMapping("/helloworld")
public class HelloWorldController {

    private HelloWorldService helloWorldService;

    public HelloWorldController(HelloWorldService helloWorldService){
        this.helloWorldService = helloWorldService;
    }
    
    @GetMapping
    public String helloWorld(){
        //return "Hello World";
        return helloWorldService.helloWorld("Murilo");
    }
}
