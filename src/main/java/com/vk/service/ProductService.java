package com.vk.service;

import com.vk.dto.request.ProductRequest;
import com.vk.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    // Create a new product.
    ProductResponse createProduct(ProductRequest productRequest);

    // Get one product by id.
    ProductResponse getProductById(Long id);

    // Get all products.
    List<ProductResponse> getAllProducts();

    // Update existing product by id.
    ProductResponse updateProduct(Long id, ProductRequest productRequest);

    // Delete product by id.
    void deleteProduct(Long id);
}
