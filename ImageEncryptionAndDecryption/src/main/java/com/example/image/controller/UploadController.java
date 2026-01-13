package com.example.image.controller;

import com.example.image.services.EncryptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class UploadController {

    @Autowired
    private EncryptionService encryptionService;

    @PostMapping("/upload")
    public ResponseEntity<byte[]> uploadAndEncrypt(
            @RequestParam("file") MultipartFile file,
            @RequestParam("password") String password) throws IOException {

        // Encrypt image
        byte[] encryptedBytes = encryptionService.encryptImage(file.getBytes(), password);

        // Return encrypted image as download
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=encrypted.png");
        headers.add(HttpHeaders.CONTENT_TYPE, "image/png");

        return new ResponseEntity<>(encryptedBytes, headers, HttpStatus.OK);
    }
}
