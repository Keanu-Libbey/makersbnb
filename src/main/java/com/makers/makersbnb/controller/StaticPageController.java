package com.makers.makersbnb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController         //Tell SB this class is a controller
public class StaticPageController {
    @GetMapping("/")    //tells SB this handles the 'GET "/"' request
    public ModelAndView landingPage() {
        return new ModelAndView("/LandingPage");
    }

    @GetMapping("/contactus")
    public String getContact() {
        return "contact@company.com";
    }
}
