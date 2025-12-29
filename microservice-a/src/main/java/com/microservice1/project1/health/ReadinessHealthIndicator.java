package com.microservice1.project1.health;

import org.jspecify.annotations.Nullable;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("ready")
public class ReadinessHealthIndicator implements HealthIndicator {

    @Override
    public @Nullable Health health() {
        // You can add DB ping, dependency checks here
        return Health.up()
                .withDetail("service", "Microservice A is ready")
                .build();
    }
}
