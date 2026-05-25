package com.auction.controllers;

import com.auction.models.User;
import com.auction.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        userService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody User user) {
        return registerUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        return userService.authenticateUser(user.getUsername(), user.getPassword())
                .map(u -> {
                    java.util.Map<String, String> response = new java.util.HashMap<>();
                    response.put("token", "fake-jwt-token-since-security-is-disabled");
                    response.put("username", u.getUsername());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.status(401).body(null));
    }

    // Additional methods for role-based access control can be added here
}