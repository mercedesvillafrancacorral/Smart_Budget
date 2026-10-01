package com.example.demo.user.infrastructure.controller;

import com.example.demo.user.application.CrudUserCase;
import com.example.demo.user.domain.User;
import com.example.demo.user.infrastructure.dto.UserInputDto;
import com.example.demo.user.infrastructure.dto.UserOutDto;
import com.example.demo.user.infrastructure.mapper.UserMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    UserMapper mapper;
    @Autowired
    CrudUserCase crudUserCase;


    //funciona
    @PostMapping("/create")
    public ResponseEntity<UserOutDto> createPerson(@Valid @RequestBody UserInputDto personDto) {
        User user = mapper.toDomain(personDto);
        User createdPerson = crudUserCase.create(user);
        return new ResponseEntity<>(mapper.toPersonOutDto(createdPerson), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserOutDto> getPerson(@PathVariable Long id){
        User user = crudUserCase.findById(id);
        UserOutDto userOutDto=mapper.toPersonOutDto(user);
        return ResponseEntity.ok(userOutDto);}

    }




