package com.example.backend1.controller;

import com.example.backend1.dto.LoginRequest;
import com.example.backend1.dto.RegisterRequest;
import com.example.backend1.model.User;
import com.example.backend1.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String role = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(Map.of("role", role));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        authService.register(user);
        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }
}