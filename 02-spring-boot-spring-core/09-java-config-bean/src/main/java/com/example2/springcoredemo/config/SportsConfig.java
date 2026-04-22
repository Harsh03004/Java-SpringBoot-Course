package com.example2.springcoredemo.config;

import com.example2.springcoredemo.common.Coach;
import com.example2.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportsConfig {
    @Bean("1234")
    public Coach swimCoach(){
        return new SwimCoach();
    }
}
