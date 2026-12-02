package com.sprint.API_Practice.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiPractice {

    @GetMapping("/srishti")
    public  String srishti(){
        return  "<h1>Hello, This is Srishti !!!</h1>";
    }

}
