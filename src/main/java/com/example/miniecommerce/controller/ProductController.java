package com.example.miniecommerce.controller;

import com.example.miniecommerce.dto.ProductCreateRequest;
import com.example.miniecommerce.dto.ProductResponse;
import com.example.miniecommerce.entity.Product;
import com.example.miniecommerce.service.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
  private final ProductService productService;

  @GetMapping
  public List<ProductResponse> list() {
    return productService.listProducts().stream().map(ProductController::toResponse).toList();
  }

  @GetMapping("/{id}")
  public ProductResponse get(@PathVariable Long id) {
    return toResponse(productService.getProduct(id));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ProductResponse create(@Valid @RequestBody ProductCreateRequest request) {
    return toResponse(productService.createProduct(request));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    productService.deleteProduct(id);
  }

  private static ProductResponse toResponse(Product product) {
    return ProductResponse.builder()
        .id(product.getId())
        .name(product.getName())
        .description(product.getDescription())
        .price(product.getPrice())
        .imageUrl(product.getImageUrl())
        .createdAt(product.getCreatedAt())
        .build();
  }
}

