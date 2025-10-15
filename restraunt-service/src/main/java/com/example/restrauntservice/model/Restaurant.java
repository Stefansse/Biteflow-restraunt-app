package com.example.restrauntservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "restaurants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String cuisineType;

    private Double rating;

    @Column(name = "address_id")
    private Long addressId; // From Address microservice

    @Column(name = "owner_id")
    private Long ownerId; // From User microservice

    @Column(name = "logo_url", columnDefinition = "text")
    private String logoUrl;
}
