package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.User;
import com.example.demo.service.HelloWorldService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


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

    @PostMapping("")    
    public String helloWorldPost(@RequestBody User body){
        return "Hello World "+body.getNome();
    }
}
