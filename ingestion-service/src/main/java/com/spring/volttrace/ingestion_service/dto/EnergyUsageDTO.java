package com.spring.volttrace.ingestion_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.Instant;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnergyUsageDTO {
    private String deviceId;
    private Double energyConsumed;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant timestamp;
}
