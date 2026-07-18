package com.example.assetpulse_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.assetpulse_backend.entity.user;

public interface UserRepository extends JpaRepository<user, Long> {

}