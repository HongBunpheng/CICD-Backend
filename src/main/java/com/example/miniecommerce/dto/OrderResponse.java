package com.example.miniecommerce.dto;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class OrderResponse {
  Long id;
  String customerName;
  Double totalPrice;
  LocalDateTime createdAt;
  List<OrderItemResponse> items;
}

