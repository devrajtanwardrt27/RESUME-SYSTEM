package com.resumebuild.Controller;

import com.resumebuild.DTO.JwtAuthResponse;
import com.resumebuild.DTO.LoginRequest;
import com.resumebuild.DTO.RegisterRequest;
import com.resumebuild.Service.AuthService;
import com.resumebuild.Security.JwtTokenProvider; 
import com.resumebuild.Repository.UserRepository; 

import jakarta.validation.Valid; 
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    
    @Autowired
    private  AuthService authService;
    
    @Autowired
    private  JwtTokenProvider tokenProvider;
    
    @Autowired
    private  UserRepository userRepository; 

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        authService.registerUser(registerRequest);
        return new ResponseEntity<>("User registered successfully!", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> loginUser(@Valid @RequestBody LoginRequest loginRequest) {
        
        String token = authService.loginUser(loginRequest);
        
        Long userId = userRepository.findByEmail(loginRequest.getEmail())
                                    .map(user -> user.getId())
                                    .orElse(null);

        JwtAuthResponse response = new JwtAuthResponse(token, "Bearer", userId);
        
        return ResponseEntity.ok(response);
    }
}