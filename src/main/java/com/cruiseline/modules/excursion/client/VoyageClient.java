package com.cruiseline.modules.excursion.client;

import com.cruiseline.modules.excursion.client.dto.VoyageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/** Reads voyage details (incl. ports of call) from voyage-service. */
@FeignClient(name = "VOYAGE-SERVICE")
public interface VoyageClient {
    @GetMapping("/api/voyages/internal/voyages/{voyageId}")
    VoyageInfo getVoyage(@PathVariable("voyageId") Long voyageId);
}
