package com.example.ecomm.order_service.client;

import com.example.ecomm.order_service.dto.ProductDto;
import com.example.ecomm.order_service.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service")
public interface UserClient {
    @GetMapping("/api/user/{id}")
    UserDto getUserById(@PathVariable("id") Long userId);

}
