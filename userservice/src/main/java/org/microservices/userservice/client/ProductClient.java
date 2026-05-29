package org.microservices.userservice.client;

import org.microservices.userservice.dto.ProductResponse;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

    @GetMapping("/products")
    ProductResponse[] getProducts();
}