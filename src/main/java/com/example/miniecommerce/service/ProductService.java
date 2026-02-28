package com.example.miniecommerce.service;

import com.example.miniecommerce.dto.ProductCreateRequest;
import com.example.miniecommerce.entity.Product;
import com.example.miniecommerce.exception.NotFoundException;
import com.example.miniecommerce.repository.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {
  private final ProductRepository productRepository;

  @Transactional(readOnly = true)
  public List<Product> listProducts() {
    return productRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Product getProduct(Long id) {
    return productRepository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("Product not found: " + id));
  }

  @Transactional
  public Product createProduct(ProductCreateRequest request) {
    Product product = new Product();
    product.setName(request.getName());
    product.setDescription(request.getDescription());
    product.setPrice(request.getPrice());
    product.setImageUrl(request.getImageUrl());
    return productRepository.save(product);
  }

  @Transactional
  public void deleteProduct(Long id) {
    if (!productRepository.existsById(id)) {
      throw new NotFoundException("Product not found: " + id);
    }
    productRepository.deleteById(id);
  }
}

