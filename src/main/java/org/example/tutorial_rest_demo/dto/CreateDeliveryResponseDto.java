package org.example.tutorial_rest_demo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateDeliveryResponseDto {
    private long deliveryId;
    private int estimatedTime;
}
