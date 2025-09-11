package com.hexagonal.hexadecimal_basico.product.aplication.service;



import com.hexagonal.hexadecimal_basico.product.domain.model.Product;
import com.hexagonal.hexadecimal_basico.product.domain.ports.in.CreateProductUseCase;
import com.hexagonal.hexadecimal_basico.product.domain.ports.in.GetAllProductsUseCase;
import com.hexagonal.hexadecimal_basico.product.domain.ports.out.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService implements GetAllProductsUseCase, CreateProductUseCase {

    private final ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}