package com.example.restrauntservice.service;


import com.example.restrauntservice.model.dto.RestaurantRequestDTO;
import com.example.restrauntservice.model.dto.RestaurantResponseDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface RestaurantService {
    RestaurantResponseDTO createRestaurant(RestaurantRequestDTO dto);
    RestaurantResponseDTO getRestaurant(Long id);
    List<RestaurantResponseDTO> getAllRestaurants();
    List<RestaurantResponseDTO> getRestaurantsByOwner(Long ownerId);
    RestaurantResponseDTO updateRestaurant(Long id, RestaurantRequestDTO dto);

    RestaurantResponseDTO updateLogo(Long restaurantId, MultipartFile file);

    void deleteRestaurant(Long id);
}
