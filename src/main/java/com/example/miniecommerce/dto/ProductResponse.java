package com.example.miniecommerce.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ProductResponse {
  Long id;
  String name;
  String description;
  Double price;
  String imageUrl;
  LocalDateTime createdAt;
}

