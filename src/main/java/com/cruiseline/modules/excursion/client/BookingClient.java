package com.cruiseline.modules.excursion.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Client to booking-service. Excursion needs to confirm the passenger has an
 * active (non-cancelled) cabin booking on the voyage before letting them book
 * a shore excursion.
 */
@FeignClient(name = "BOOKING-SERVICE")
public interface BookingClient {

    @GetMapping("/api/bookings/internal/active")
    boolean hasActiveBooking(@RequestParam("passengerId") Long passengerId,
                             @RequestParam("voyageId") Long voyageId);
}
