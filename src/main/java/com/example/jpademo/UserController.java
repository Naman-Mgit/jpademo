package com.example.jpademo;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
         this.userService=userService;
    }

    @PostMapping
    public  UserClassSpringboot createUser(@RequestBody UserClassSpringboot user){
          return userService.createUser(user);
    }
    @GetMapping
    public List<UserClassSpringboot> getUsers(){
         return userService.getUsers();
    }
}
