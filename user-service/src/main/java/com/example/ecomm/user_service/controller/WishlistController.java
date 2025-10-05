package com.example.ecomm.user_service.controller;

import com.example.ecomm.user_service.dto.ProductDto;
import com.example.ecomm.user_service.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @PostMapping("/{userId}/add/{productId}")
    public ResponseEntity<?> addToWishlist(@PathVariable Long userId, @PathVariable Long productId){
        return wishlistService.addToWishlist(userId,productId);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductDto>> getWishlist(@RequestParam Long userId){
         return wishlistService.getWishlist(userId);
    }


}
