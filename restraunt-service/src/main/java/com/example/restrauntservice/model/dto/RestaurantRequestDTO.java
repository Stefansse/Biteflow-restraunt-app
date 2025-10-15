package com.example.restrauntservice.model.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantRequestDTO {

    @NotBlank
    private String name;

    private String description;

    @Email
    @NotBlank
    private String email;

    private String phone;

    private String cuisineType;

    @PositiveOrZero
    private Double rating;

    private Long addressId;

    @NotNull
    private Long ownerId;

    // Logo URL is optional during creation
    private String logoUrl;
}
