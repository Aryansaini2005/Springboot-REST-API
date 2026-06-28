package com.saini.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")

    public String greet() {
        return "welcome to new york city";
    }

    @RequestMapping("/about")
    public String about() {
        return "New york is in America";
    }
}
