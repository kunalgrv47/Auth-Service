package com.example.service;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.entity.User;

public interface AuthService {
    
	void register(RegisterRequest request);
    
	String login(LoginRequest request);
	
	User findByUsername(String username);
}