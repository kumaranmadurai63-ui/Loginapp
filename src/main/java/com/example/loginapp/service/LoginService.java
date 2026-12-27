package com.example.loginapp.service;

import com.example.loginapp.entity.User;
import com.example.loginapp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public boolean validateLogin(String username,
                                 String password) {

        Optional<User> user =
                userRepository.findByUsername(username);

        if (user.isPresent()) {
            return encoder.matches(
                    password,
                    user.get().getPassword()
            );
        }

        return false;
    }
}