package com.taylorsz.fmm.service;

import com.taylorsz.fmm.model.User;
import com.taylorsz.fmm.repository.UserRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(User user){
        return userRepository.save(user);
    }
}
