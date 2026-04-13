package com.example.demo.user.application;


import com.example.demo.user.domain.User;
import com.example.demo.user.domain.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CrudUserCaseImpl implements CrudUserCase{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User create (User user){
        return userRepository.save(user);
    }

    @Override
    public User findByName(String name) {
        return userRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Person with " + name + " not found"));
    }

    @Override
    public User update(String name, User updatedUser){
        User userToUpdate = userRepository.findByName(name)
                .orElseThrow(()->new EntityNotFoundException("Person with "+ name +" not found"));

        if (updatedUser.getName()!=null){
            userToUpdate.setName(updatedUser.getName());
        }

        if (updatedUser.getEmail()!=null){
            userToUpdate.setEmail(updatedUser.getEmail());
        }

        if (updatedUser.getUsername()!=null){
            userToUpdate.setUsername(updatedUser.getUsername());
        }
        if (updatedUser.getMonthlyIncome() != 0.0f) {
            userToUpdate.setMonthlyIncome(updatedUser.getMonthlyIncome());
        }
        if (updatedUser.getPassword() != null) {
            userToUpdate.setPassword(updatedUser.getPassword());
        }
        if (updatedUser.getSavingGoal() != 0.0f) {
            userToUpdate.setSavingGoal(updatedUser.getSavingGoal());
        }

        return userRepository.save(userToUpdate);


    }

    @Override
    public void delete (Long id){
        userRepository.deleteById(id);
    }
}
