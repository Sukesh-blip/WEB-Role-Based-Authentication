package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/admin")
    public String adminPage() {
        return "admin"; // corresponds to admin.html
    }

    @GetMapping("/user")
    public String userPage() {
        return "user"; // corresponds to user.html
    }

    @GetMapping("/error")
    public String errorPage() {
        return "error"; // corresponds to error.html
    }
}
