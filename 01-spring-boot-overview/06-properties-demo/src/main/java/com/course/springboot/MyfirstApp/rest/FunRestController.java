package com.course.springboot.MyfirstApp.rest;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController



public class FunRestController {
    //Injecting properties for coach name and team name
    @Value("${coach.name}")
    private String CoachName;

    @Value("${team.name}")
    private String TeamName;

    @GetMapping("/teaminfo")
    public String teaminfo(){
        return "Coach:" + CoachName + ", Team Name:" + TeamName;
    }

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
