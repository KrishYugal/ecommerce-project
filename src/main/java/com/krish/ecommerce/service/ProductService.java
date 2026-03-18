package com.krish.ecommerce.service;

import com.krish.ecommerce.dto.ProductDTO;
import com.krish.ecommerce.entity.Product;
import com.krish.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {


    @Autowired
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public Product addProduct(ProductDTO dto){
        Product product=new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(dto.getCategory());
        product.setStock(dto.getStock());
        product.setImageUrl(dto.getImageUrl());

        return productRepository.save(product);
    }

    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(null);
    }

    public Product updateProduct(Long id,Product product){
        Product existing=productRepository.findById(id).orElseThrow(null);

        if(existing!=null){
            existing.setName(product.getName());
            existing.setDescription(product.getDescription());
            existing.setPrice(product.getPrice());
            existing.setCategory(product.getCategory());
            existing.setStock(product.getStock());
            existing.setImageUrl(product.getImageUrl());

            return productRepository.save(existing);
        }
        return null;
    }
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}
