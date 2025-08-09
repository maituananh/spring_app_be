package com.anhmt.spring_app.entity;

import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("products")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

  @Id private UUID id;

  private String name;

  private String description;

  private double price;

  @Column("created_at")
  @CreatedDate
  private Instant createdAt;

  @Column("updated_at")
  @LastModifiedDate
  private Instant updatedAt;
}
