package com.example.SpringSecurity.service;

import com.example.SpringSecurity.Model.UserDetailsPrinciple;
import com.example.SpringSecurity.Model.Users;
import com.example.SpringSecurity.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Fetching user: " + username);
        Users user1 = repo.findByUsername(username);

        if(user1 != null){
            return new UserDetailsPrinciple(user1); //created our work userdetails class
        } else {
            System.out.println("No user found");
            throw new UsernameNotFoundException("No user found");
        }


    }
}
