package com.product.server.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.product.server.model.Product;
import com.product.server.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CloudinaryService cloudinaryService;

    // Create a new product
    // public Product createProduct(Product product) {
    //     return productRepo.save(product);
    // }

    public Product createProduct(Product product, MultipartFile imageFile, MultipartFile videoFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(imageFile);
            product.setImageUrl(imageUrl);
        }
        if (videoFile != null && !videoFile.isEmpty()) {
            String videoUrl = cloudinaryService.uploadVideo(videoFile);
            product.setVideoUrl(videoUrl);
        }
       
        return productRepo.save(product);
    }

    // Get a product by ID
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // Update an existing product
    // public Product updateProduct(Long id, Product updatedProduct) {
    //     return productRepo.findById(id).map(product -> {
    //         product.setName(updatedProduct.getName());
    //         product.setDescription(updatedProduct.getDescription());
    //         product.setPrice(updatedProduct.getPrice());
    //         return productRepo.save(product);
    //     }).orElse(null);
    // }

    public Product updateProduct(Long id, Product updatedProduct, MultipartFile imageFile, MultipartFile videoFile) throws IOException {
        return productRepo.findById(id).map(product -> {
            product.setName(updatedProduct.getName());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());

            // 📸Upload new image if provided
            if (imageFile != null && !imageFile.isEmpty()) {
                try {
                    String imageUrl = cloudinaryService.uploadImage(imageFile);
                    product.setImageUrl(imageUrl);
                } catch (IOException e) {
                    // Handle the exception, re-throw or return null
                    throw new RuntimeException("Failed to upload image during update", e);
                }
            }

            //🔃🎥 For video
            if (videoFile != null && !videoFile.isEmpty()) {
                try {
                    String videoUrl = cloudinaryService.uploadVideo(videoFile);
                    product.setVideoUrl(videoUrl);
                } catch (IOException e) {
                    throw new RuntimeException("Failed to upload video during update", e);
                }
            }
            
            return productRepo.save(product);
        }).orElse(null);
    }

    // Delete a product by ID
    public boolean deleteProduct(Long id) {
        if (productRepo.existsById(id)) {
            productRepo.deleteById(id);
            return true;
        }
        return false;
    }

}
