package com.example.chatapp.controller;


import com.example.chatapp.dto.CreatUser;
import com.example.chatapp.model.UserModel;
import com.example.chatapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;

    @PostMapping("/add")
    public UUID addUser(@RequestBody CreatUser creatUser) {
        return userRepository.addUser(creatUser.getUsername());
    }

    @GetMapping("/ueser-number")
    public int getUserNumber() {
        return userRepository.getUserCount();
    }
}
