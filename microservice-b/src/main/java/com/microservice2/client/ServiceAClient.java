package com.microservice2.client;

import com.microservice2.dto.UserDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
public class ServiceAClient {

    private final WebClient webClient;
    private final String serviceABaseUrl;

    public ServiceAClient(WebClient webClient,
                          @Value("${service-a.base-url}") String serviceABaseUrl) {
        this.webClient = webClient;
        this.serviceABaseUrl = serviceABaseUrl;
    }

    public List<UserDto> getUsersFromServiceA() {
        return webClient.get()
                .uri(serviceABaseUrl + "/api/users")
                .retrieve()
                .bodyToFlux(UserDto.class)
                .collectList()
                .block();
    }
}
