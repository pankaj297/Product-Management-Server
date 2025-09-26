package com.product.server.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.product.server.model.Product;
import com.product.server.service.ProductService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import com.fasterxml.jackson.databind.ObjectMapper;

// @CrossOrigin(origins = "http://localhost:5173") //for React.js
// @CrossOrigin(origins = "http://localhost:3000") // For Next.js
// @CrossOrigin

@RestController
@CrossOrigin(origins = "http://localhost:5173") //for React.js
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    

    @PostMapping(value = "/add", consumes = "multipart/form-data")
    public ResponseEntity<?> createProduct(@RequestPart("product") String productJson,
            @RequestPart("image") MultipartFile imageFile,
            @RequestPart(value = "video", required = false) MultipartFile videoFile) {
      
     try {
            ObjectMapper mapper = new ObjectMapper();
            Product product = mapper.readValue(productJson, Product.class);

            Product createdProduct = productService.createProduct(product, imageFile, videoFile);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to upload image or create product");
        }
    }


    // Get All Products
    @GetMapping("")
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // Get Product by ID
    @GetMapping("{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
    }

  
    @PutMapping(value = "/update/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> updateProduct(@PathVariable Long id,
            @RequestPart("product") String productJson,
            @RequestPart(value = "image", required = false) MultipartFile imageFile,
            @RequestPart(value = "video", required = false) MultipartFile videoFile
             ) {
      try {
            ObjectMapper mapper = new ObjectMapper();
            Product updatedProduct = mapper.readValue(productJson, Product.class);

            Product product = productService.updateProduct(id, updatedProduct, imageFile, videoFile);
            if (product != null) {
                return ResponseEntity.ok(product);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
            }
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to upload image or update product");
        }
    }

    // Delete Product
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        boolean deleted = productService.deleteProduct(id);
        if (deleted) {
            return ResponseEntity.ok("Product deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
    }

}
