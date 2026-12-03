package com.spring.volttrace.ingestion_service.service.implementation;

import com.spring.volttrace.ingestion_service.dto.EnergyUsageDTO;
import com.spring.volttrace.ingestion_service.service.abstraction.IngestionService;
import com.spring.volttrace.kafka.event.EnergyUsageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = {Exception.class, RuntimeException.class})
@Slf4j
public class IngestionServiceImplementation implements IngestionService {

    private final KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate;


    @Override
    public void ingestEnergyUsage(EnergyUsageDTO energyUsageDTO) {
        EnergyUsageEvent event = EnergyUsageEvent.builder()
                .deviceId(energyUsageDTO.getDeviceId())
                .energyConsumed(energyUsageDTO.getEnergyConsumed())
                .timestamp(energyUsageDTO.getTimestamp())
                .build();
        kafkaTemplate.send("energy-usage", event).whenComplete((result, exception) -> {
            if (exception != null) {
                log.error("Failed to send energy usage event to Kafka: {}", event, exception);
                return;
            }

            log.info("Energy usage event sent to Kafka topic {} at partition {} offset {}: {}",
                    result.getRecordMetadata().topic(),
                    result.getRecordMetadata().partition(),
                    result.getRecordMetadata().offset(),
                    event);
        });
    }

}
