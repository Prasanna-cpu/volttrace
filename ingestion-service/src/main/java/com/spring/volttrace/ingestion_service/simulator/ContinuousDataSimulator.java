package com.spring.volttrace.ingestion_service.simulator;

import com.spring.volttrace.ingestion_service.dto.EnergyUsageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Random;
import java.util.UUID;

@Component
@Slf4j
public class ContinuousDataSimulator implements CommandLineRunner {

    private final RestClient restClient = RestClient.create();
    private final Random random = new Random();

    @Value("${simulation.requests-per-interval}")
    private int requestsPerInterval;

    @Value("${simulation.endpoint}")
    private String endpoint;

    @Value("${simulation.interval-ms}")
    private long intervalMs;

    @Override
    public void run(String... args) throws Exception {
        log.info("Continuous data simulator started. Sending {} requests every {} ms to endpoint: {}",
                requestsPerInterval, intervalMs, endpoint);
    }

    @Scheduled(fixedRateString = "${simulation.interval-ms}")
    public void sendMockData(){

        for(int i = 0; i < requestsPerInterval; i++){
            EnergyUsageDTO dto = EnergyUsageDTO.builder()
                    .deviceId(UUID.randomUUID().toString())
                    .energyConsumed(Math.round(random.nextDouble(0.0, 2.0) * 100.0) / 100.0)
                    .timestamp(LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant())
                    .build();

            restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(dto)
                    .retrieve()
                    .toBodilessEntity();

            log.info("Sent mock data: {}", dto);
        }
    }
}
