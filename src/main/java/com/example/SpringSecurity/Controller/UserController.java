package com.example.SpringSecurity.Controller;

import com.example.SpringSecurity.Model.Users;
import com.example.SpringSecurity.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UsersService usersService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user){
        return usersService.register(user);
    }
}
