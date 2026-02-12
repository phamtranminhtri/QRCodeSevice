package com.example.qrcodesevice;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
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
    private static final Set<String> IMAGE_TYPES = Set.of("png", "jpeg", "gif");

    @GetMapping("/api/health")
    public ResponseEntity<Integer> ping() {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/api/qrcode")
    public ResponseEntity<?> retrieveQr(
            @RequestParam String contents,
            @RequestParam int size,
            @RequestParam String type
    ) {
       if (contents == null || contents.isEmpty()) {
           return ResponseEntity
                   .badRequest()
                   .contentType(MediaType.APPLICATION_JSON)
                   .body(Map.of("error", "Contents cannot be null or blank"));
       }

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

//        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_RGB);
//        Graphics2D g = image.createGraphics();
//
//        g.setColor(Color.WHITE);
//        g.fillRect(0, 0, size, size);

        BufferedImage image = createQr(contents, size);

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

    private static BufferedImage createQr(String data, int size) {
        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = writer.encode(data, BarcodeFormat.QR_CODE, size, size);
            return MatrixToImageWriter.toBufferedImage(bitMatrix);
        } catch (WriterException e) {
            throw new RuntimeException(e);
        }
    }
}
