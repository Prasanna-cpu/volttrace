package com.spring.volttrace.ingestion_service.service.abstraction;

import com.spring.volttrace.ingestion_service.dto.EnergyUsageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

public interface IngestionService {
    void ingestEnergyUsage(EnergyUsageDTO energyUsageDTO);
}
