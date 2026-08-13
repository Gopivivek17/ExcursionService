package com.cruiseline.modules.excursion.internal;

import com.cruiseline.modules.excursion.repository.ExcursionBookingRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

/** Service-to-service endpoints for analytics. */
@Tag(name = "Excursion (internal)", description = "Service-to-service endpoints")
@RestController
@RequestMapping("/api/excursions/internal")
public class ExcursionInternalController {

    private final ExcursionBookingRepository bookingRepository;

    @Operation(summary = "Count of excursion bookings for a voyage (for analytics)")
    @GetMapping("/voyage-stats/{voyageId}")
    public long excursionBookings(@PathVariable Long voyageId) {
        return bookingRepository.countByVoyageId(voyageId);
    }

    public ExcursionInternalController(ExcursionBookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
}
