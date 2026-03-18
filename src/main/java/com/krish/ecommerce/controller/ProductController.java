package com.krish.ecommerce.controller;

import com.krish.ecommerce.dto.ProductDTO;
import com.krish.ecommerce.entity.Product;
import com.krish.ecommerce.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ✅ Public — home page + products page
    @GetMapping("/all")
    public List<Product> getAllProduct() {
        return productService.getAllProduct();
    }

    // ✅ Public — cart page fetches individual products
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // ✅ Admin only — add product
    @PostMapping("/admin/add")
    public Product addProduct(@RequestBody ProductDTO dto) {
        return productService.addProduct(dto);
    }

    // ✅ Admin only — update product
    @PutMapping("/admin/update/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // ✅ Admin only — delete product
    @DeleteMapping("/admin/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}