package com.product.server.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class CloudinaryService {

    @Autowired
    private Cloudinary cloudinary;

    public String uploadImage(MultipartFile file) throws IOException {
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            return uploadResult.get("url").toString();
        } catch (IOException e) {
            // Log the exception or handle it as needed
            throw new IOException("Failed to upload image to Cloudinary", e);
        }
    }

    //Uploading videos
    public String uploadVideo(MultipartFile file) throws IOException {
        try{
            Map params = new HashMap();
            params.put("resource_type", "video"); // Specify the resource type as video
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), params);
            return uploadResult.get("url").toString();
        } catch (IOException e) {
            throw new IOException("Failed to upload video to cloudinary", e);
        }
    }

}