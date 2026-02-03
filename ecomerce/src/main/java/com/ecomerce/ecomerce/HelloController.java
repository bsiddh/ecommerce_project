package com.ecomerce.ecomerce;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String getFirst(){
        return "Hello spring";
    }
}
