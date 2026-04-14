package com.alexis.crudproducts.repository;

import com.alexis.crudproducts.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> { }
