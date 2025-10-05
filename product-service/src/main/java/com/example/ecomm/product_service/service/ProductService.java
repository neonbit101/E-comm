package com.example.ecomm.product_service.service;

import com.example.ecomm.product_service.dto.ProductDto;
import com.example.ecomm.product_service.model.Products;
import com.example.ecomm.product_service.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    //Create Product
    public ProductDto createProduct(ProductDto productDto){

        Products product = Products.builder()
                .id(productDto.getId())
                .name(productDto.getName())
                .description(productDto.getDescription())
                .price(productDto.getPrice())
                .build();
        productRepo.save(product);

        return productDto;

    }

    // Mapping Product to ProductDto
    public ProductDto mapToDto(Products product){
        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();

    }

    // Get all Products
    public List<ProductDto> getAllProducts(){
        List<Products> products = productRepo.findAll();
        return products.stream().map(this::mapToDto)
                .toList();
    }

    // Get product by Id
    public ProductDto getProductById(Long id){
        Products product = productRepo.findById(id).orElseThrow(()->new  RuntimeException("Product doesn't exist"));
        return mapToDto(product);

    }

    //Update product
    public ProductDto updateProduct(Long id, ProductDto productDto){
        Products product = productRepo.findById(id).orElseThrow(()->new  RuntimeException("Product doesn't exist"));
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        productRepo.save(product);
        return mapToDto(product);
    }

    //Delete product
    public void deleteProduct(Long id){
        if(!productRepo.existsById(id)){
            throw new RuntimeException("Product doesn't exist");
        }

        productRepo.deleteById(id);
    }
}
