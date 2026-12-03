package com.spring.volttrace.ingestion_service.controller;


import com.spring.volttrace.ingestion_service.service.abstraction.IngestionService;
import com.spring.volttrace.ingestion_service.dto.EnergyUsageDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ingestion")
@RequiredArgsConstructor
public class IngestionController {

    private final IngestionService ingestionService;

    @PostMapping("/create")
    public ResponseEntity<Object> ingestData(@RequestBody EnergyUsageDTO energyUsageDTO){
        ingestionService.ingestEnergyUsage(energyUsageDTO);
        return ResponseEntity.status(HttpStatus.OK)
                .body("Data ingested successfully");
    }

}
