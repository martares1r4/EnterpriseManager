package com.mkitdep.EnterpriseManager;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public String hello(){
        return "Hello world!";
    }
}

class User {
    private Long id;
    private String firstName;
    private String lastName;
}