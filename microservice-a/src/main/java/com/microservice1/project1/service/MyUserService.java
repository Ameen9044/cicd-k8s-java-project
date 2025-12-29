package com.microservice1.project1.service;

import com.microservice1.project1.entity.User;
import com.microservice1.project1.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MyUserService {

    private final UserRepository repository;

    public MyUserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(String name) {
        return repository.save(new User(name));
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }
}
