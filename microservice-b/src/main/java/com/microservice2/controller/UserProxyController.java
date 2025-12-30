package com.microservice2.controller;

import com.microservice2.client.ServiceAClient;
import com.microservice2.dto.UserDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserProxyController {

    private final ServiceAClient serviceAClient;

    public UserProxyController(ServiceAClient serviceAClient) {
        this.serviceAClient = serviceAClient;
    }

    @GetMapping("/users-from-service-a")
    public List<UserDto> fetchUsers() {
        return serviceAClient.getUsersFromServiceA();
    }
}
