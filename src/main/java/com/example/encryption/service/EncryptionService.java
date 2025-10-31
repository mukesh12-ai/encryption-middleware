package com.example.encryption.service;

import com.example.encryption.model.TransactionPayload;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface EncryptionService {
    ResponseEntity<?> encryptPayload(TransactionPayload payload);
    ResponseEntity<?> decryptPayload(Map<String, String> encryptedMap);
    ResponseEntity<?> processTransaction(TransactionPayload payload);
}
