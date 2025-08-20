package com.example.firstapi.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String hello(){
        return "Hello welcome to mubeen world";
    }
    @GetMapping("/about")
    public String about(){
        return "this is about mubeen world";
    }
}
