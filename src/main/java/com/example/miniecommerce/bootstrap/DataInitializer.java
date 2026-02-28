package com.example.miniecommerce.bootstrap;

import com.example.miniecommerce.entity.Product;
import com.example.miniecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
  private final ProductRepository productRepository;

  @Override
  public void run(String... args) {
    if (productRepository.count() > 0) {
      return;
    }

    productRepository.save(seed("Laptop", "Laptop", 999.0, null));
    productRepository.save(seed("Phone", "Phone", 499.0, null));
    productRepository.save(seed("Headphones", "Headphones", 199.0, null));
  }

  private static Product seed(String name, String description, Double price, String imageUrl) {
    Product product = new Product();
    product.setName(name);
    product.setDescription(description);
    product.setPrice(price);
    product.setImageUrl(imageUrl);
    return product;
  }
}

