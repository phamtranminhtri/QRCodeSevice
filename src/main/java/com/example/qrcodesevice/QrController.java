package com.example.qrcodesevice;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.Set;

@RestController
public class QrController {
//    private final int width = 250, height = 250;
    private final Set<String> IMAGE_TYPES = Set.of("png", "jpeg", "gif");

    @GetMapping("/api/health")
    public ResponseEntity<Integer> ping() {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/api/qrcode")
    public ResponseEntity<?> retrieveQr(@RequestParam int size, @RequestParam String type) {
        if (size < 150 || size > 350) {
            return ResponseEntity
                    .badRequest()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("error", "Image size must be between 150 and 350 pixels"));
        }

        if (!IMAGE_TYPES.contains(type)) {
            return ResponseEntity
                    .badRequest()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("error", "Only png, jpeg and gif image types are supported"));
        }

        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, size, size);

        MediaType imageType = switch (type) {
            case "png" -> MediaType.IMAGE_PNG;
            case "jpeg" -> MediaType.IMAGE_JPEG;
            case "gif" -> MediaType.IMAGE_GIF;
            default -> MediaType.IMAGE_PNG;
        };

        return ResponseEntity
                .ok()
                .contentType(imageType)
                .body(image);
    }
}
