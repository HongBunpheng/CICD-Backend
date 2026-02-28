package com.example.miniecommerce.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class OrderItemResponse {
  Long id;
  ProductResponse product;
  Integer quantity;
}

