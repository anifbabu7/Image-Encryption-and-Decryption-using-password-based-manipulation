package com.example.image.services;

import org.springframework.stereotype.Service;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class EncryptionService {

    public byte[] encryptImage(byte[] imageBytes, String password) throws IOException {
        int key = Math.abs(password.hashCode()); // Positive key

        BufferedImage image = ImageIO.read(new ByteArrayInputStream(imageBytes));
        if (image == null) throw new IOException("Unsupported image format");

        int width = image.getWidth(), height = image.getHeight();

        // XOR every pixel (R,G,B channels)
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixel = image.getRGB(x, y);
                int r = (pixel >> 16) & 0xFF;
                int g = (pixel >> 8) & 0xFF;
                int b = pixel & 0xFF;

                r ^= key & 0xFF;
                g ^= (key >> 8) & 0xFF;
                b ^= (key >> 16) & 0xFF;

                pixel = 0xFF000000 | (r << 16) | (g << 8) | b; // Keep alpha
                image.setRGB(x, y, pixel);
            }
        }

        // Write as PNG (universal format)
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", baos);
        return baos.toByteArray();
    }

    public byte[] decryptImage(byte[] encryptedBytes, String password) throws IOException {
        return encryptImage(encryptedBytes, password); // XOR reverses itself
    }
}
