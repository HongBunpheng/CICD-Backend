package com.example.miniecommerce.service;

import com.example.miniecommerce.dto.OrderCreateRequest;
import com.example.miniecommerce.dto.OrderItemRequest;
import com.example.miniecommerce.dto.OrderItemResponse;
import com.example.miniecommerce.dto.OrderResponse;
import com.example.miniecommerce.dto.ProductResponse;
import com.example.miniecommerce.entity.Order;
import com.example.miniecommerce.entity.OrderItem;
import com.example.miniecommerce.entity.Product;
import com.example.miniecommerce.exception.NotFoundException;
import com.example.miniecommerce.repository.OrderRepository;
import com.example.miniecommerce.repository.ProductRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderService {
  private final ProductRepository productRepository;
  private final OrderRepository orderRepository;

  @Transactional
  public OrderResponse createOrder(OrderCreateRequest request) {
    List<OrderItemRequest> itemRequests = request.getItems();
    Map<Long, Product> productsById = fetchProducts(itemRequests);

    Order order = new Order();
    order.setCustomerName(request.getCustomerName());

    double total = 0.0;
    for (OrderItemRequest itemRequest : itemRequests) {
      Product product = productsById.get(itemRequest.getProductId());
      int quantity = itemRequest.getQuantity();
      total += product.getPrice() * quantity;

      OrderItem item = new OrderItem();
      item.setProduct(product);
      item.setQuantity(quantity);
      order.addItem(item);
    }

    order.setTotalPrice(total);
    Order saved = orderRepository.saveAndFlush(order);
    return toResponse(saved);
  }

  private Map<Long, Product> fetchProducts(List<OrderItemRequest> items) {
    Map<Long, Product> productsById = new HashMap<>();
    for (OrderItemRequest item : items) {
      Long productId = item.getProductId();
      if (productsById.containsKey(productId)) {
        continue;
      }
      Product product =
          productRepository
              .findById(productId)
              .orElseThrow(() -> new NotFoundException("Product not found: " + productId));
      productsById.put(productId, product);
    }
    return productsById;
  }

  private static OrderResponse toResponse(Order order) {
    List<OrderItemResponse> items =
        order.getItems().stream()
            .map(
                item -> {
                  Product product = item.getProduct();
                  ProductResponse productResponse =
                      ProductResponse.builder()
                          .id(product.getId())
                          .name(product.getName())
                          .description(product.getDescription())
                          .price(product.getPrice())
                          .imageUrl(product.getImageUrl())
                          .createdAt(product.getCreatedAt())
                          .build();

                  return OrderItemResponse.builder()
                      .id(item.getId())
                      .product(productResponse)
                      .quantity(item.getQuantity())
                      .build();
                })
            .toList();

    return OrderResponse.builder()
        .id(order.getId())
        .customerName(order.getCustomerName())
        .totalPrice(order.getTotalPrice())
        .createdAt(order.getCreatedAt())
        .items(items)
        .build();
  }
}
