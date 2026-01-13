package com.example.image.controller;

import com.example.image.services.EncryptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class EncryptController {

    @Autowired
    private EncryptionService encryptionService;

    @PostMapping("/encrypt")
    public ResponseEntity<byte[]> encryptImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("password") String password) throws IOException {

        byte[] encryptedBytes = encryptionService.encryptImage(file.getBytes(), password);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(org.springframework.http.MediaType.IMAGE_PNG);
        headers.setContentDispositionFormData("attachment", "encrypted.png");

        return ResponseEntity.ok()
                .headers(headers)
                .body(encryptedBytes);
    }
}
