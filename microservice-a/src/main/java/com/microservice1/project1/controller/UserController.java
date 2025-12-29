package com.microservice1.project1.controller;

import com.microservice1.project1.entity.User;
import com.microservice1.project1.service.MyUserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final MyUserService service;

    public UserController(MyUserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestParam String name) {
        return service.createUser(name);
    }

    @GetMapping
    public List<User> list() {
        return service.getAllUsers();
    }
}
