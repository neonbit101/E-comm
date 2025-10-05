package com.example.ecomm.user_service.service;


import com.example.ecomm.user_service.Client.ProductClient;
import com.example.ecomm.user_service.dto.ProductDto;
import com.example.ecomm.user_service.dto.UserDto;
import com.example.ecomm.user_service.model.User;
import com.example.ecomm.user_service.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final ProductClient productClient;

    public UserService(UserRepo userRepo, ProductClient productClient) {
        this.userRepo = userRepo;
        this.productClient = productClient;
    }

    //Create Product
    public UserDto createUser(UserDto userDto){

        User user = User.builder()
                .id(userDto.getId())
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .build();
        userRepo.save(user);

        return userDto;

    }

    // Mapping Product to ProductDto
    public UserDto mapToDto(User user){
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();

    }

    // Get all Products
    public List<UserDto> getAllUsers(){
        List<User> users = userRepo.findAll();
        return users.stream().map(this::mapToDto)
                .toList();
    }

    // Get product by Id
    public UserDto getUserById(Long id){
        User user = userRepo.findById(id).orElseThrow(()->new  RuntimeException("User doesn't exist"));
        return mapToDto(user);

    }
    //Get Favourite Product - Inter process communication
    public UserDto getUserWithFavouriteProduct(@PathVariable Long id){

        //Getting User with Id
        User user = userRepo.findById(id).orElseThrow(()->new RuntimeException("User doesn't exist") );
        ProductDto product = null;
        try{
            // Getting the product
            product = productClient.getProductById(user.getFavoriteProductId());
        } catch (Exception e) {
            System.out.println("Failed to fetch product: "+e.getMessage());
        }

        //Returning the DTO object
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setFavouriteProduct(product);
        return dto;

    }

    //Update product
    public UserDto updateUser(Long id, UserDto userDto){
        User user = userRepo.findById(id).orElseThrow(()->new  RuntimeException("User doesn't exist"));
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        userRepo.save(user);
        return mapToDto(user);
    }

    //Delete product
    public void deleteUser(Long id){
        if(!userRepo.existsById(id)){
            throw new RuntimeException("User doesn't exist");
        }

        userRepo.deleteById(id);
    }


}