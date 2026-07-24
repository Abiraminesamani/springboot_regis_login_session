package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entities.UserEntity;
import com.example.demo.repositories.UserRepo;
@Service
public class UserService {

    @Autowired
    private UserRepo userrepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserEntity register(UserEntity user) {

       
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userrepo.save(user);
    }

    public UserEntity login(String email, String password) {
        UserEntity user = userrepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return user;
    }


}