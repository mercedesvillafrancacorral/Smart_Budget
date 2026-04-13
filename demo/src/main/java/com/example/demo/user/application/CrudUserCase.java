package com.example.demo.user.application;

import com.example.demo.user.domain.User;


public interface CrudUserCase {

    User create (User user);
    User findByName(String name);
    User update(String name, User updatedUser);
    void delete(Long id);

}
