package com.example.loginapp.controller;

import com.example.loginapp.entity.User;
import com.example.loginapp.service.LoginService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        boolean valid = loginService.validateLogin(
                user.getUsername(),
                user.getPassword()
        );

        if (valid) {
            return ResponseEntity.ok(
                    Map.of("message", "Login Successful")
            );
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(
                        "message", "Invalid Username or Password"
                ));
    }
}