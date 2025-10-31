package com.example.encryption.controller;

import com.example.encryption.model.TransactionPayload;
import com.example.encryption.service.EncryptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class EncryptionController {

    private final EncryptionService encryptionService;

    public EncryptionController(EncryptionService encryptionService) {
        this.encryptionService = encryptionService;
    }

    @PostMapping("/encrypt")
    public ResponseEntity<?> encrypt(@RequestBody TransactionPayload payload) {
        return encryptionService.encryptPayload(payload);
    }

    @PostMapping("/decrypt")
    public ResponseEntity<?> decrypt(@RequestBody Map<String, String> encryptedMap) {
        return encryptionService.decryptPayload(encryptedMap);
    }

    @PostMapping("/process")
    public ResponseEntity<?> process(@RequestBody TransactionPayload payload) {
        return encryptionService.processTransaction(payload);
    }
}
