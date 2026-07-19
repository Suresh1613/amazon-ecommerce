package com.ecommerce.app.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ecommerce.app.model.Product;
import com.ecommerce.app.repository.ProductRepository;


@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {


private final ProductRepository repository;


public ProductController(ProductRepository repository){
this.repository=repository;
}


@GetMapping
public List<Product> getProducts(){

return repository.findAll();

}


@PostMapping
public Product addProduct(@RequestBody Product product){

return repository.save(product);

}

}
