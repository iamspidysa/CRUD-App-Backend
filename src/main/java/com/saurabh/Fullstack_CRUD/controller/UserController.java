package com.saurabh.Fullstack_CRUD.controller;

import com.saurabh.Fullstack_CRUD.exception.UserNotFoundException;
import com.saurabh.Fullstack_CRUD.model.User;
import com.saurabh.Fullstack_CRUD.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class UserController {

    @Autowired
    UserRepo userRepo;

    // Saving Data into DB
    @PostMapping("/user")
    public User addUser(@RequestBody User user){
    return userRepo.save(user);
    }

    @GetMapping({"/users","/"})
    public List<User> fetchUser(){
        return userRepo.findAll();
    }

    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable Long id){
        return userRepo.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    @PutMapping("/user/{id}")
    public User addUser(@PathVariable Long id, @RequestBody User newUser){
        return userRepo.findById(id)
                .map(user -> {
                    user.setUsername(newUser.getUsername());
                    user.setName((newUser.getName()));
                    user.setEmail(newUser.getEmail());
                    return userRepo.save(user);
                }).orElseThrow(() -> new UserNotFoundException(id));
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id){
        if(!userRepo.existsById(id)){
            throw new UserNotFoundException(id);
        }else {
            userRepo.deleteById(id);
            String s = "Deleted User Successfully with id " + id;
            return s;
        }
    }
}
