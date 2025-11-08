package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Users;
import com.example.demo.repository.AuthRepository;

@Service
public class AuthService {
	
	@Autowired
	AuthRepository authRepo;
	public Users verify(String name) {
		Users user = authRepo.findByName(name);
		return user;
	}
}
