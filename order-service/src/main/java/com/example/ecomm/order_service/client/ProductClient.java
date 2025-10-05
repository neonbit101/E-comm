package com.example.ecomm.order_service.client;

import com.example.ecomm.order_service.dto.ProductDto;
import com.example.ecomm.order_service.dto.UserDto;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/api/product/{id}")
    ProductDto getProductById(@PathVariable Long id);

}
