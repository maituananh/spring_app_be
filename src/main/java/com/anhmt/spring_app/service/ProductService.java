package com.anhmt.spring_app.service;

import com.anhmt.spring_app.dto.Product;
import com.anhmt.spring_app.dto.ProductCreateDtoReq;
import com.anhmt.spring_app.dto.ProductUpdateDtoReq;
import com.anhmt.spring_app.entity.ProductEntity;
import com.anhmt.spring_app.repository.ProductRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

  private final ProductRepository productRepository;

  public List<Product> getAll() {
    List<ProductEntity> productEntities = Streamable.of(productRepository.findAll()).toList();
    return productEntities.stream().map(Product::new).toList();
  }

  public Product createProduct(ProductCreateDtoReq productCreateDtoReq) {
    ProductEntity productEntity = new ProductEntity();
    productEntity.setName(productCreateDtoReq.getName());
    productEntity.setDescription(productCreateDtoReq.getDescription());
    productEntity.setPrice(productCreateDtoReq.getPrice());
    productEntity.setCreatedAt(Instant.now());
    productEntity.setUpdatedAt(Instant.now());

    ProductEntity savedProductEntity = productRepository.save(productEntity);
    return new Product(savedProductEntity);
  }

  public void deleteProduct(UUID id) {
    getProductById(id);
    productRepository.deleteById(id);
  }

  public Product updateProduct(UUID id, ProductUpdateDtoReq productUpdateDtoReq) {
    Product product = getProductById(id);

    ProductEntity entity = new ProductEntity();
    entity.setId(id);
    entity.setName(productUpdateDtoReq.getName() == null ? product.getName() : productUpdateDtoReq.getName());
    entity.setDescription(productUpdateDtoReq.getDescription() == null ? product.getDescription() : productUpdateDtoReq.getDescription());
    entity.setPrice(productUpdateDtoReq.getPrice() == 0 ? product.getPrice() : productUpdateDtoReq.getPrice());
    entity.setCreatedAt(product.getCreatedAt());
    entity.setUpdatedAt(Instant.now());

    return new Product(productRepository.save(entity));
  }

  public Product getProductById(UUID id) {
    Optional<ProductEntity> productEntity = productRepository.findById(id);
    return productEntity
        .map(Product::new)
        .orElseThrow(() -> new IllegalArgumentException("Product not found"));
  }
}
