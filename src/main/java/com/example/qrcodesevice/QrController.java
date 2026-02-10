package com.example.qrcodesevice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class QrController {
    @GetMapping("/api/health")
    public ResponseEntity<Integer> ping() {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/api/qrcode")
    public ResponseEntity<String> retrieveQr() {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }
}
