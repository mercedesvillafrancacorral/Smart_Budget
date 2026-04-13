package com.example.demo.user.infrastructure.jpa;

import com.example.demo.user.domain.User;
import com.example.demo.user.domain.UserRepository;
import com.example.demo.user.infrastructure.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UserJpaAdapter implements UserRepository {

    @Autowired
    private UserJpaRepository jpaRepository;

    @Autowired
    private UserMapper mapper;

    @Override
    public User save(User person) {
        UserJpa jpaEntity = mapper.toJpaEntity(person);
        UserJpa savedEntity = jpaRepository.save(jpaEntity);
        return mapper.toDomain(savedEntity);
    }


    @Override
    public Optional<User> findByName(String name) {
        return jpaRepository.findByName(name).stream()
                .map(entity -> mapper.toDomain(entity))
                .findFirst();
    }

    @Override
    public List<User> findByUsername(String name) {
        return jpaRepository.findByUsername(name).stream()
                .map((entity) -> mapper.toDomain(entity))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
