package com.securitydemo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello! This is a public API";
    }

    @GetMapping("/user/profile")
    public String userProfile(Authentication authentication) {
        return "Welcome " + authentication.getName();
    }
}
