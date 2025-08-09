package com.anhmt.spring_app.repository;

import com.anhmt.spring_app.entity.ProductEntity;
import java.util.UUID;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends CrudRepository<ProductEntity, UUID> {}
