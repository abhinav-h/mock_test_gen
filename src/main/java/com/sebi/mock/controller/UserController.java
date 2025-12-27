package com.sebi.mock.controller;

import com.sebi.mock.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        // TODO: Implement user registration logic
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable Long userId) {
        // TODO: Implement get user logic
        return ResponseEntity.ok(new User());
    }

}
