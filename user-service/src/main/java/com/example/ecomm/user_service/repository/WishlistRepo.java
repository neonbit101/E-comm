package com.example.ecomm.user_service.repository;

import com.example.ecomm.user_service.model.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WishlistRepo extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findAllByUserId(Long userId);
}
