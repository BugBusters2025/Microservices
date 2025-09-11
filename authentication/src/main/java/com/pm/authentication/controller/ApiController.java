package com.pm.authentication.controller;

import com.pm.authentication.entity.User;
import com.pm.authentication.service.JwtService;
import com.pm.authentication.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    private final UserService userService;
    private final JwtService jwtService;

    public ApiController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @GetMapping("/health-check")
    public String healthCheck() {
        return "APIs are working";
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String login(User user) {
        return jwtService.generateToken(user);
    }
}
