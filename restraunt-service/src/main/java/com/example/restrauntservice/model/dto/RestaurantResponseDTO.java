package com.example.restrauntservice.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantResponseDTO {
    private Long id;
    private String name;
    private String description;
    private String email;
    private String phone;
    private String cuisineType;
    private Double rating;
    private Long addressId;
    private Long ownerId;
    private String logoUrl;
}
