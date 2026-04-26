package com.agrochain.controller;

import com.agrochain.model.User;
import com.agrochain.repository.UserRepository;
import com.agrochain.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")

public class AuthController {
	
	 @Autowired private UserRepository userRepo;
	    @Autowired private AuthenticationManager authManager;
	    @Autowired private JwtUtil jwtUtil;
	    @Autowired private PasswordEncoder encoder;

	    @PostMapping("/register")
	    public ResponseEntity<String> register(@RequestBody User user) {
	        if (userRepo.existsByUsername(user.getUsername()))
	            return ResponseEntity.badRequest().body("Username already exists");

	        user.setPassword(encoder.encode(user.getPassword()));
	        userRepo.save(user);
	        return ResponseEntity.ok("User registered successfully");
	    }

	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody User login) {
	        authManager.authenticate(
	            new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword())
	        );

	        String token = jwtUtil.generateToken(login.getUsername());
	        return ResponseEntity.ok(Map.of("token", token));
	    }
	}

