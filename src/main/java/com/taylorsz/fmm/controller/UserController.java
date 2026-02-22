package com.taylorsz.fmm.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taylorsz.fmm.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.taylorsz.fmm.dto.CreateUser;
import com.taylorsz.fmm.model.User;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<CreateUser> postMethodName(@RequestBody CreateUser dto) {
        User user = User.builder().name(dto.name()).quota(dto.quota()).usedSpace(0.0f).build();
        User createUser = userService.register(user);
        CreateUser response = new CreateUser(createUser.getName(), createUser.getQuota());
        return ResponseEntity.created(null).body(response);
    }
}
