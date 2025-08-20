package com.example.firstapi.Service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String sayHello() {
        return "this is service page to write buissness logic ";
    }
}
