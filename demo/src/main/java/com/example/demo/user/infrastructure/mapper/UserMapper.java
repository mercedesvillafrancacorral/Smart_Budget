package com.example.demo.user.infrastructure.mapper;


import com.example.demo.user.domain.User;
import com.example.demo.user.infrastructure.dto.UserInputDto;
import com.example.demo.user.infrastructure.dto.UserOutDto;
import com.example.demo.user.infrastructure.jpa.UserJpa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserJpa toJpaEntity(User domain);

    User toDomain( UserJpa entity);


    User toDomain (UserInputDto dto);

    UserOutDto toPersonOutDto(User user);



}
