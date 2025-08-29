package com.example.bookstore.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.bookstore.model.Users;
import com.example.bookstore.repo.UserRepo;
import com.example.bookstore.service.JWTService;

@Service
public class UserService {
    
    @Autowired
    private UserRepo repo;

    @Autowired
    private JWTService jwtService;

    @Autowired
    AuthenticationManager authManager;
    
      @Autowired
    private PasswordEncoder encoder ;


    public Users register(Users user){
        user.setPassword(encoder.encode(user.getPassword()));
       return repo.save(user);

    }

    public String verify(Users user) {
       Authentication authentication = 
                   authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

                   if(authentication.isAuthenticated())
                   return jwtService.generateToken(user.getUsername());
       return "fail";
    }
}
