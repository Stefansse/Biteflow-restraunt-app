package com.example.restrauntservice.service.impl;

import com.example.restrauntservice.model.Restaurant;
import com.example.restrauntservice.model.dto.RestaurantRequestDTO;
import com.example.restrauntservice.model.dto.RestaurantResponseDTO;
import com.example.restrauntservice.model.mapper.RestaurantMapper;
import com.example.restrauntservice.repo.RestaurantRepository;
import com.example.restrauntservice.service.FileStorageService;
import com.example.restrauntservice.service.RestaurantService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper mapper;
    private final FileStorageService fileStorageService;

    @Override
    public RestaurantResponseDTO createRestaurant(RestaurantRequestDTO dto) {
        Restaurant restaurant = mapper.toEntity(dto);
        return mapper.toDTO(restaurantRepository.save(restaurant));
    }

    @Override
    public RestaurantResponseDTO getRestaurant(Long id) {
        return restaurantRepository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    @Override
    public List<RestaurantResponseDTO> getAllRestaurants() {
        return restaurantRepository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RestaurantResponseDTO> getRestaurantsByOwner(Long ownerId) {
        return restaurantRepository.findByOwnerId(ownerId)
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RestaurantResponseDTO updateRestaurant(Long id, RestaurantRequestDTO dto) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
        restaurant.setName(dto.getName());
        restaurant.setDescription(dto.getDescription());
        restaurant.setEmail(dto.getEmail());
        restaurant.setPhone(dto.getPhone());
        restaurant.setCuisineType(dto.getCuisineType());
        restaurant.setRating(dto.getRating());
        restaurant.setAddressId(dto.getAddressId());
        restaurant.setOwnerId(dto.getOwnerId());
        // logoUrl updated separately via updateLogo
        return mapper.toDTO(restaurantRepository.save(restaurant));
    }

    @Override
    public void deleteRestaurant(Long id) {
        restaurantRepository.deleteById(id);
    }

    @Override
    public RestaurantResponseDTO updateLogo(Long restaurantId, MultipartFile file) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        String objectName = "restaurant-" + restaurantId + "-" + file.getOriginalFilename();
        String logoUrl = fileStorageService.uploadFile(file, objectName);

        restaurant.setLogoUrl(logoUrl);
        return mapper.toDTO(restaurantRepository.save(restaurant));
    }
}
