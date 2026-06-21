package com.vk.service;

import com.vk.dto.request.ProductRequest;
import com.vk.dto.response.ProductResponse;
import com.vk.entity.Product;
import com.vk.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductServiceImpl implements ProductService {

    AtomicLong KeyGenerator = new AtomicLong(100);
    Map<Long, Product> productMap = new ConcurrentHashMap<>();

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Long primaryKey = KeyGenerator.getAndIncrement();
        Product product = new Product(
                primaryKey,
                productRequest.name(),
                productRequest.description(),
                productRequest.price(),
                productRequest.quantity()
        );
        productMap.put(primaryKey, product);
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.getQuantity());
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = productMap.get(id);
        if (product == null) {
            throw new ProductNotFoundException("Product Not Found!");
        }
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.getQuantity());
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return productMap
                .values()
                .stream()
                .map(product -> new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.getQuantity()))
                .toList();
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product product = productMap.get(id);
        if (product == null) {
            throw new ProductNotFoundException("Product Not Found!");
        }
        Product updatedProduct = new Product(
                product.getId(),
                productRequest.name(),
                productRequest.description(),
                productRequest.price(),
                productRequest.quantity()
        );
        productMap.put(product.getId(), updatedProduct);
        return new ProductResponse(
                updatedProduct.getId(),
                updatedProduct.getName(),
                updatedProduct.getDescription(),
                updatedProduct.getPrice(),
                updatedProduct.getQuantity()
        );
    }

    @Override
    public void deleteProduct(Long id) {
        if (productMap.get(id) == null) {
            throw new ProductNotFoundException("Product Not Found!");
        }
        productMap.remove(id);
    }
}
