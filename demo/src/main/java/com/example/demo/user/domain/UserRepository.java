package com.example.demo.user.domain;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save (User user);
    List<User> findByUsername (String username);
    void deleteById(Long id);
    Optional<User> findByName(String name);
}
