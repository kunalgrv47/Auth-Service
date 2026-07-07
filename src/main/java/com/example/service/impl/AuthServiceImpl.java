package com.example.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.AuthService;
import com.example.util.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public void register(RegisterRequest request) {
		User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
		
	}

	@Override
	public String login(LoginRequest request) {
		
		User user = userRepository.findByUsername(request.getUsername())
	            .orElseThrow(() -> new RuntimeException("User not found"));
		
	    boolean passwordMatch = passwordEncoder.matches(request.getPassword(), user.getPassword());

	    if (!passwordMatch) {
	        throw new RuntimeException("Invalid password");
	    }

	    // ✅ Generate JWT and return it
	    return jwtUtil.generateToken(user.getUsername());
	    
	}

	@Override
	public User findByUsername(String username) {
		return userRepository.findByUsername(username)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	}

}
