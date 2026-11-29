package com.example.device.controller;

import com.example.device.common.Result;
import com.example.device.dto.LoginRequest;
import com.example.device.dto.RegisterRequest;
import com.example.device.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Result<Long> register(@RequestBody RegisterRequest req) {
        return Result.ok(userService.register(req));
    }

    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginRequest req) {
        return Result.ok(userService.login(req));
    }
}
