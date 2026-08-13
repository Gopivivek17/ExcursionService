package com.cruiseline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Excursion microservice — owns shore excursions, excursion bookings and
 * manifests. Calls booking-service (verify an active cabin booking) and
 * notification-service (graceful gateway). Registers as EXCURSION-SERVICE;
 * gateway routes /api/excursions/**.
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableFeignClients
public class ExcursionServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExcursionServiceApplication.class, args);
    }
}
