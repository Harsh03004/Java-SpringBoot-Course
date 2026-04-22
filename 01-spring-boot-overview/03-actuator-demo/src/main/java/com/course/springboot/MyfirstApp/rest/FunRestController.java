package com.course.springboot.MyfirstApp.rest;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {
    @GetMapping("/")
    public String sayHello(){
        return "Hello World";
    }

    @GetMapping("/workout")
    public String getdailyWorkout(){
        return "Go to the Gym 5 times a Week!";
    }

    @GetMapping("/1")
    public String getone(){
        return "1";
    }
}
