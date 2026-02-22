package com.nihal.simpleWebapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homecontroller {

    @RequestMapping("/")
    public String greet() {
        return "Welcome to Nihalwebpage";
    }

    @RequestMapping("/about")
    public String about() {
        return "This is the about page";
    }
}
