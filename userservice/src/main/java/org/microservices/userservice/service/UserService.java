package org.microservices.userservice.service;

import org.microservices.userservice.dto.ProductResponse;
import org.microservices.userservice.entity.User;
import org.microservices.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
@Service
public class UserService {
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

//    public UserService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }

    public UserService(UserRepository userRepository, RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.restTemplate = restTemplate;
    }

    public User saveUser(User user){
        return userRepository.save(user);
    }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    public User getUserById(Long id){ return userRepository.findById(id).orElse(null);}
    public ProductResponse[] getProducts() {
        return restTemplate.getForObject("http://PRODUCT-SERVICE/products", ProductResponse[].class);
    }
}
