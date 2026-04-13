package com.example.demo.user.infrastructure.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserJpa,Long> {
    Optional<UserJpa> findByName(String name);
    Optional<UserJpa> findByUsername(String name);
}
