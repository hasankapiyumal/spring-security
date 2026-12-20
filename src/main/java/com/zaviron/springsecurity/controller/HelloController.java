package com.zaviron.springsecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class HelloController {
    @GetMapping
    public String  hello(HttpServletRequest request){
        return "this is session id : "+request.getSession().getId();
    }
}
