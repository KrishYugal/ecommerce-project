package com.krish.ecommerce.controller;

import com.krish.ecommerce.entity.Product;
import com.krish.ecommerce.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    private final ProductRepository repo;

    public AdminController(ProductRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/product")
    public Product addProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    @PutMapping("/product/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {

        Product p = repo.findById(id).orElseThrow();

        p.setName(product.getName());
        p.setPrice(product.getPrice());
        p.setImageUrl(product.getImageUrl());

        return repo.save(p);
    }

    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable Long id) {

        repo.deleteById(id);

        return "Deleted";
    }

    @GetMapping("/products")
    public List<Product> getAll() {
        return repo.findAll();
    }
}
