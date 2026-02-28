package com.example.miniecommerce.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.Data;

@Data
public class OrderCreateRequest {
  @NotBlank private String customerName;

  @Valid
  @NotEmpty
  private List<OrderItemRequest> items;
}

