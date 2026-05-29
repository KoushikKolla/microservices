package org.microservices.productservice.service;

import org.microservices.productservice.entity.Product;
import org.microservices.productservice.exception.ProductNotFoundException;
import org.microservices.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    public Product getProductById(Long id){
        System.out.println("SERVICE METHOD EXECUTED");
        return productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product not found by id : "+id));
    }
    public Product updateProductPrice(Long id,double price){
        Product existingProduct=productRepository.findById(id).orElse(null);
        if(existingProduct!=null){
            existingProduct.setPrice(price);
            return productRepository.save(existingProduct);
        }
        return null;
    }

    public String deleteProduct(Long id) {
        Product existingProduct = productRepository.findById(id).orElse(null);
        if (existingProduct != null) {
            productRepository.deleteById(id);
            return "Product Deleted Successfully";
        }
        return "Product Not Found";
    }
}
