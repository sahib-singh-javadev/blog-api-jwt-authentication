package com.blogAPI.blogAPI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.blogAPI.blogAPI.dto.AuthResponse;
import com.blogAPI.blogAPI.dto.LoginRequest;
import com.blogAPI.blogAPI.dto.RegisterRequest;
import com.blogAPI.blogAPI.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        return authService.register(request);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
    }

