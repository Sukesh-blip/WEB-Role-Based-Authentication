package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Users;

public interface AuthRepository extends JpaRepository<Users, Integer> {
public Users findByName(String name);
}
