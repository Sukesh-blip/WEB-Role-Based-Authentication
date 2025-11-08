package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entities.Users;
import com.example.demo.services.AuthService;

@Controller
public class AuthController {

    @Autowired
    AuthService authServ;

    @PostMapping("/verify")
    public String verify(@RequestParam String name, @RequestParam String password) {
        Users user = authServ.verify(name);

        if (user == null || !user.getPassword().equals(password)) {
            return "redirect:/error";
        }

        if (user.getRole().equalsIgnoreCase("Admin")) {
            return "redirect:/admin";
        } else {
            return "redirect:/user";
        }
    }
}
