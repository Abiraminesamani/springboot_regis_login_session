package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.LoginRequestDto;
import com.example.demo.entities.UserEntity;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public String register(@RequestBody UserEntity user) {
        userService.register(user);
        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDto request,
                        HttpSession session) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
        request.getEmail(),
        request.getPassword()
)
                );
         SecurityContext securityContext = SecurityContextHolder.createEmptyContext();

    // Store Authentication
    securityContext.setAuthentication(authentication);

    // Set in SecurityContextHolder
    SecurityContextHolder.setContext(securityContext);

    // Store in HttpSession
    session.setAttribute(
            HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
            securityContext
    );
        session.setAttribute("user", authentication.getName());

        return "Login Successful\nSession ID : " + session.getId();
        
    }
}