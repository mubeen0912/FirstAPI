package com.example.firstapi.Controller;

// this is dummy clkass that shows , we did not use controller directly to get the method
// instead of using this we use service method to get the method
// this is correct method to handle .

import com.example.firstapi.Service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceController {

    @Autowired // injects helloservice object , wich means = new HelloService()
    HelloService helloService;
    @GetMapping("/service")
    public String service(){
        return helloService.sayHello();
    }
}
