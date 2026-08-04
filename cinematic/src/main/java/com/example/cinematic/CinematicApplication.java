package com.example.cinematic; // THIS LINE IS MANDATORY

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CinematicApplication {

    public static void main(String[] args) {
        SpringApplication.run(CinematicApplication.class, args);
        System.out.println("Hello world start my sir");
    }
}