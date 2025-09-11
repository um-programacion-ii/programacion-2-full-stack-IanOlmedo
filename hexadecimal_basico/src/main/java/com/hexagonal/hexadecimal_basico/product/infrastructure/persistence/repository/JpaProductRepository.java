package com.hexagonal.hexadecimal_basico.product.infrastructure.persistence.repository;

import com.hexagonal.hexadecimal_basico.product.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaProductRepository extends JpaRepository<Product, Long> {


}
