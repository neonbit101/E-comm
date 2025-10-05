package com.example.ecomm.user_service.service;

import com.example.ecomm.user_service.Client.ProductClient;
import com.example.ecomm.user_service.dto.ProductDto;
import com.example.ecomm.user_service.model.WishlistItem;
import com.example.ecomm.user_service.repository.WishlistRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor

public class WishlistService {

    private final WishlistRepo wishlistRepo;
    private final ProductClient productClient;

    // Add a product to User's Wishlist

    public ResponseEntity<?> addToWishlist(Long userId, Long productId){

        ProductDto product;
        try {
            product = productClient.getProductById(productId);
        } catch (Exception e) {
            log.error("Error fetching product: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to fetch product info.");
        }

       WishlistItem item  =  WishlistItem.builder().userId(userId).productId(productId).build();
       wishlistRepo.save(item);

        return ResponseEntity.ok("Wishlist Added Successfully");


    }

    public ResponseEntity<List<ProductDto>> getWishlist(Long userId){
        //Wishlist Items
        List<WishlistItem> items = wishlistRepo.findAllByUserId(userId);
        List<ProductDto> products = items.stream().map(item->{
            try{
                return productClient.getProductById(item.getProductId());
            }
            catch(Exception e){
                log.warn("Failed to fetch product with ID: {}", item.getProductId(), e);
                return null;
            }


        })
        .filter(Objects::nonNull)
        .toList();
        return ResponseEntity.ok(products);

    }

}
