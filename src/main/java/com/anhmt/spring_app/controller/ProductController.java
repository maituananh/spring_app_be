package com.anhmt.spring_app.controller;

import com.anhmt.spring_app.dto.Product;
import com.anhmt.spring_app.dto.ProductCreateDtoReq;
import com.anhmt.spring_app.dto.ProductUpdateDtoReq;
import com.anhmt.spring_app.service.ProductService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

  private final ProductService productService;

  @GetMapping
  public List<Product> getAll() {
    return productService.getAll();
  }

  @GetMapping(value = "/{id}")
  public Product getById(@PathVariable UUID id) {
    return productService.getProductById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Product create(@RequestBody ProductCreateDtoReq productCreateDtoReq) {
    return productService.createProduct(productCreateDtoReq);
  }

  @DeleteMapping(value = "/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable UUID id) {
    productService.deleteProduct(id);
  }

  @PutMapping(value = "/{id}")
  public Product update(
          @PathVariable UUID id,
          @RequestBody ProductUpdateDtoReq productUpdateDtoReq) {
    return productService.updateProduct(id, productUpdateDtoReq);
  }
}
