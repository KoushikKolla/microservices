package org.microservices.productservice.controller;

import jakarta.validation.Valid;
import org.microservices.productservice.dto.PriceUpdateRequest;
import org.microservices.productservice.entity.Product;
import org.microservices.productservice.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product saveProduct(@Valid @RequestBody Product product){
        return productService.saveProduct(product);
    }
    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        Product product=productService.getProductById(id);
        return ResponseEntity.ok(product);
    }
    @PatchMapping("/{id}/price")
    public ResponseEntity<Product> updateProductPrice(@PathVariable Long id, @RequestBody PriceUpdateRequest request){
        Product updatedProduct=productService.updateProductPrice(id,request.getPrice());
        return ResponseEntity.ok(updatedProduct);
    }
    @DeleteMapping({"/{id}"})
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
         productService.deleteProduct(id);
         return ResponseEntity.ok("Product deleted successfully");
    }
}
