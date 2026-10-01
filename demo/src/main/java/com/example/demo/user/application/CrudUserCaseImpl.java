package com.example.demo.user.application;


import com.example.demo.user.domain.User;
import com.example.demo.user.domain.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CrudUserCaseImpl implements CrudUserCase{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User create (User user){
        return userRepository.save(user);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Person with " + id + " not found"));
    }


    @Override
    public User update(Long id, User updatedUser){
        User userToUpdate = findById(id);

        if (updatedUser.getName()!=null){
            userToUpdate.setName(updatedUser.getName());
        }

        if (updatedUser.getEmail()!=null){
            userToUpdate.setEmail(updatedUser.getEmail());
        }

        if (updatedUser.getUsername()!=null){
            userToUpdate.setUsername(updatedUser.getUsername());
        }
        if (updatedUser.getMonthlyIncome() != null) {
            userToUpdate.setMonthlyIncome(updatedUser.getMonthlyIncome());
        }
        if (updatedUser.getPassword() != null) {
            userToUpdate.setPassword(updatedUser.getPassword());
        }


        return userRepository.save(userToUpdate);


    }

    @Override
    public void delete (Long id){
        userRepository.deleteById(id);
    }
}
