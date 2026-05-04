package com.code_with_java.helloworld.controller;

import com.code_with_java.helloworld.service.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    @Qualifier("v1")
    private IMessageService service;


    @GetMapping("/hello")
    public String dizHello() {
        return service.sayCustomMessage("Hello World");

    }
}
