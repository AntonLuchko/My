package com.example.demo.services.impl;

import com.example.demo.repositories.UserRepository;
import com.example.demo.services.UsersService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UsersService {
   @Autowired
    private UserRepository userRepository;
}
