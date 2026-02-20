package com.zestIndia.services.Impl;

import com.zestIndia.dto.ProductRequest;
import com.zestIndia.dto.ProductResponse;
import com.zestIndia.entity.Product;
import com.zestIndia.repository.ProductRepository;
import com.zestIndia.services.ProductService;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;


    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {

        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setCreatedBy("ADMIN");
        product.setCreatedOn(LocalDateTime.now());

        repository.save(product);

        return map(product);
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Product not found"));
        return map(product);
    }

    @Override
    public Page<ProductResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::map);
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Product not found"));

        product.setProductName(request.getProductName());
        product.setModifiedBy("ADMIN");
        product.setModifiedOn(LocalDateTime.now());

        repository.save(product);

        return map(product);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private ProductResponse map(Product p) {
        ProductResponse response = new ProductResponse();
        response.setId(p.getId());
        response.setProductName(p.getProductName());
        return response;
    }
}