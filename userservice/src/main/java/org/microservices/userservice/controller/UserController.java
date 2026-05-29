package org.microservices.userservice.controller;

import org.microservices.userservice.client.ProductClient;
import org.microservices.userservice.dto.ProductResponse;
import org.microservices.userservice.entity.User;
import org.microservices.userservice.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;


import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    //    private final RestTemplate restTemplate;
    private final ProductClient productClient;

    public UserController(UserService userService, ProductClient productClient) {
        this.userService = userService;
        this.productClient = productClient;
    }
    @PostMapping
    public User saveUser(@RequestBody User user) {
       return userService.saveUser(user);
    }
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){ return userService.getUserById(id);}
    @GetMapping("/products")
    public ProductResponse[] getProducts() {
        return productClient.getProducts();
    }
}
