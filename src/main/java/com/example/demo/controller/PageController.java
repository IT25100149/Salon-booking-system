package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/customer-page")
    public String customerPage() {
        return "customer";
    }

    @GetMapping("/appointment-page")
    public String appointmentPage() {
        return "appointment";
    }

    @GetMapping("/profile-page")
    public String profilePage() {
        return "profile";
    }

    @GetMapping("/login-page")
    public String loginPage() {
        return "login";
    }
}