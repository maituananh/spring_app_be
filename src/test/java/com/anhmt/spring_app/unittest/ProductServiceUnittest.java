package com.anhmt.spring_app.unittest;

import com.anhmt.spring_app.dto.Product;
import com.anhmt.spring_app.dto.ProductCreateDtoReq;
import com.anhmt.spring_app.entity.ProductEntity;
import com.anhmt.spring_app.repository.ProductRepository;
import com.anhmt.spring_app.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;
import java.util.stream.IntStream;

@ExtendWith(MockitoExtension.class)
public class ProductServiceUnittest {
    @Mock private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void testDeleteProduct() {
        UUID id = UUID.randomUUID();

        Mockito.doNothing().when(productRepository).deleteById(id);

        Mockito.when(productRepository.findById(id)).thenReturn(Optional.of(
                new ProductEntity(id, "name", "description", 1000.0)
        ));
        productService.deleteProduct(id);
        Mockito.verify(productRepository, Mockito.times(1)).deleteById(id);
    }

    @Test
    void testDeleteProductWithIdNotFound() {
        UUID id = UUID.randomUUID();
        Mockito.when(productRepository.findById(id)).thenReturn(Optional.empty());

        Assertions.assertThrows(IllegalArgumentException.class, () -> productService.deleteProduct(id));
    }

    @Test
    void testSaveProduct() {
        UUID id = UUID.randomUUID();

        ProductCreateDtoReq productCreateDtoReq = new ProductCreateDtoReq();
        productCreateDtoReq.setName("name");
        productCreateDtoReq.setDescription("description");
        productCreateDtoReq.setPrice(1000.0);

        ProductEntity productEntity = new ProductEntity(id,
                productCreateDtoReq.getName(), productCreateDtoReq.getDescription(), productCreateDtoReq.getPrice());

        ProductEntity productBeforeSave = new ProductEntity();
        productBeforeSave.setName(productEntity.getName());
        productBeforeSave.setDescription(productEntity.getDescription());
        productBeforeSave.setPrice(productEntity.getPrice());

        Mockito.when(productRepository.save(productBeforeSave)).thenReturn(productEntity);

        Product product = productService.createProduct(productCreateDtoReq);

        Assertions.assertEquals(product.getId(), id);
        Assertions.assertEquals(product.getName(), productCreateDtoReq.getName());
        Assertions.assertEquals(product.getDescription(), productCreateDtoReq.getDescription());
        Assertions.assertEquals(product.getPrice(), productCreateDtoReq.getPrice());
    }

    @Test
    void testGetAllProducts() {
        List<ProductEntity> productEntities = List.of(
                new ProductEntity(UUID.randomUUID(), "name", "description", 1000.0),
                new ProductEntity(UUID.randomUUID(), "name1", "description1", 2000.0)
        );

        Iterable<ProductEntity> entities = productEntities;
        Mockito.when(productRepository.findAll()).thenReturn(entities);

        List<Product> products = productService.getAll();

        for (int i = 0; i < products.size(); i++) {
            Assertions.assertEquals(products.get(i).getId(), productEntities.get(i).getId());
            Assertions.assertEquals(products.get(i).getName(), productEntities.get(i).getName());
            Assertions.assertEquals(products.get(i).getDescription(), productEntities.get(i).getDescription());
            Assertions.assertEquals(products.get(i).getPrice(), productEntities.get(i).getPrice());
        }
    }
}
