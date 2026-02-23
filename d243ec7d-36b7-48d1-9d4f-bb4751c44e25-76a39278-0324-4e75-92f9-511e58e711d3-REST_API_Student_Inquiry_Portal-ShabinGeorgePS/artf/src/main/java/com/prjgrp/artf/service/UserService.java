package com.prjgrp.artf.service;

import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prjgrp.artf.model.User;
import com.prjgrp.artf.repository.UserRepository;

@Service

public class UserService {

    @Autowired
    private UserRepository userRepository;
    public User createUser(User user){
        return userRepository.save(user);
    }
    public User getUserById(Long id){
        return userRepository.findById(id).orElse(null);
     }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    public User updateUser(Long id, User updatedUser){
           User user=getUserById(id);
           user.setUsername(updatedUser.getUsername());
           user.setEmail(updatedUser.getEmail());
        return userRepository.save(user);

    }
    public void deleteUser(Long id){
        User user=getUserById(id);
        userRepository.delete(user);
    }

}
