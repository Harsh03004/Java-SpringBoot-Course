package com.example2.springcoredemo.rest;


import com.example2.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private Coach mycoach;
    @Autowired
    public DemoController(
            @Qualifier("cricketCoach")Coach thecoach){
        System.out.println("In constructor:" + getClass().getSimpleName());
        mycoach = thecoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return mycoach.getDailyWorkout();
    }
}
