package com.sprint.API_Practice.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiPractice {

    @GetMapping("/srishti")
    public  String srishti(){
        return  "<h1>Hello, This is Srishti !!!</h1>";
    }


    @GetMapping("/sonali")
    public  String sonali(){
        return  "<h1>Hello, This is Sonali !!!</h1>";
    }

    @GetMapping("/KavyaVankayalapati")
    public String KavyaVankayalapati(){
        return "<h2> Hi, I'm Kavya Vankayalapati Working as Java Intern in Capgemini.</h2>";
    }
    @GetMapping("/altamash")
    public String altamash(){
        return "<h2> Hi, I'm Altamash Working as Java Intern in Capgemini.</h2>";
    }

    @GetMapping("/Aravinth")
    public String Aravinth(){
        return "<h2> Hi, I'm Aravinth Working as Java Intern in Capgemini.</h2>";
    }

}
