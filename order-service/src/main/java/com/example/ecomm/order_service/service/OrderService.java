package com.example.ecomm.order_service.service;

import com.example.ecomm.order_service.client.ProductClient;
import com.example.ecomm.order_service.client.UserClient;
import com.example.ecomm.order_service.dto.OrderItemRequest;
import com.example.ecomm.order_service.dto.OrderRequest;
import com.example.ecomm.order_service.dto.ProductDto;
import com.example.ecomm.order_service.dto.UserDto;
import com.example.ecomm.order_service.model.Order;
import com.example.ecomm.order_service.model.OrderItem;
import com.example.ecomm.order_service.repository.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final UserClient userClient;
    private final ProductClient productClient;

    public Order placeOrder(OrderRequest request){
        // Validate User
        try{
            userClient.getUserById(request.getUserId());
        }catch(Exception e){
            throw new RuntimeException("User not found with the Id: "+request.getUserId());
        }

        //Process Items
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount=  BigDecimal.ZERO;
        for(OrderItemRequest itemRequest : request.getItems()){
            //Fetch product to get price
            ProductDto product=null;
            try{
                product = productClient.getProductById(itemRequest.getProductId());
            }catch(Exception e){
                throw new RuntimeException("Product not found with the Id: "+itemRequest.getProductId());
            }
            BigDecimal itemPrice = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalAmount = totalAmount.add(itemPrice);

            //CREATE A NEW ORDER ITEM
            OrderItem item = OrderItem.builder()
                            .productId( itemRequest.getProductId())
                            .quantity(itemRequest.getQuantity())
                            .price(product.getPrice())
                            .build();
            orderItems.add(item);

        }

        Order order = Order.builder()
                            .userId(request.getUserId())
                           .orderDate(LocalDateTime.now())

                           .status("PLACED")
                           .items(orderItems)
                           .totalAmount(totalAmount)
                           .build();

        return orderRepo.save(order);

    }



    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepo.findByUserId(userId);
    }


}
