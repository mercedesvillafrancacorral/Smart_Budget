package com.example.demo.user.application;

import com.example.demo.user.domain.User;


public interface CrudUserCase {

    User create (User user);
    User findById(Long id);
    User update(Long id, User updatedUser);
    void delete(Long id);

}
