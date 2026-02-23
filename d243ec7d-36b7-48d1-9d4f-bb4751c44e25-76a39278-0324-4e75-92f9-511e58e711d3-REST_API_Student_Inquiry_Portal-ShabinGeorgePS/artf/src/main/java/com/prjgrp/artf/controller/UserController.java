package com.prjgrp.artf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prjgrp.artf.model.User;
import com.prjgrp.artf.service.UserService;

import java.util.*;
@RestController
@RequestMapping("/users")
public class UserController {

    // @Autowired
    // private UserService userService;

    // @PostMapping
    // public User createUser(@RequestBody User user){
    //     User createdUser= userService.createUser(user);
    //     return userService.createUser(createdUser);
    //     //return new ResponseEntity<>(userService.creatUser(user), HttpStatus.CREATED);
    // }
    // @GetMapping("/{id}")
    // public User getUserById(@PathVariable Long id){
    //     return userService.getUserById(id);
    // }
    // @GetMapping
    // public List<User> getAllUsers(){
    //     return userService.getAllUsers();
    // }

    // @PutMapping("/{id}")
    // public User updateUser(@PathVariable Long id, @RequestBody User user){
    //     User updatedUser = userService.updateUser(id, user);
    //     return userService.updateUser(id, updatedUser);
    // }

    // @DeleteMapping("/{id}")
    // public User deleteUser(@PathVariable Long id){
    //     userService.deleteUser(id);
    //     return null;
    // }
}
