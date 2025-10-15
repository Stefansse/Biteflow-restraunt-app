package com.example.restrauntservice.model.mapper;


import com.example.restrauntservice.model.Restaurant;
import com.example.restrauntservice.model.dto.RestaurantRequestDTO;
import com.example.restrauntservice.model.dto.RestaurantResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class RestaurantMapper {

    public Restaurant toEntity(RestaurantRequestDTO dto) {
        return Restaurant.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .cuisineType(dto.getCuisineType())
                .rating(dto.getRating())
                .addressId(dto.getAddressId())
                .ownerId(dto.getOwnerId())
                .logoUrl(dto.getLogoUrl())
                .build();
    }

    public RestaurantResponseDTO toDTO(Restaurant entity) {
        return RestaurantResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .cuisineType(entity.getCuisineType())
                .rating(entity.getRating())
                .addressId(entity.getAddressId())
                .ownerId(entity.getOwnerId())
                .logoUrl(entity.getLogoUrl())
                .build();
    }
}
