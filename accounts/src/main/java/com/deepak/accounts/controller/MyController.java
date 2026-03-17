package com.deepak.accounts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @GetMapping("hello/{name}")
    public String sayHello(@PathVariable String name){
        return "Hello "+name+" Ji";
    }
}
