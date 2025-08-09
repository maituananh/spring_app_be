package com.anhmt.spring_app.dto;

import com.anhmt.spring_app.entity.ProductEntity;

import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product {
  private UUID id;
  private String name;
  private String description;
  private double price;
  private Instant createdAt;
  private Instant updatedAt;

  public Product(ProductEntity productEntity) {
    this.id = productEntity.getId();
    this.name = productEntity.getName();
    this.description = productEntity.getDescription();
    this.price = productEntity.getPrice();
    this.createdAt = productEntity.getCreatedAt();
    this.updatedAt = productEntity.getUpdatedAt();
  }
}
