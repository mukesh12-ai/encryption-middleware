package com.example.encryption.service;

import com.example.encryption.model.TransactionPayload;
import com.example.encryption.util.AESUtil;
import com.example.encryption.util.RSAUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.KeyPair;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
public class EncryptionServiceImpl implements EncryptionService {

    private static final Logger logger = LoggerFactory.getLogger(EncryptionServiceImpl.class);
    private final KeyPair rsaKeyPair;
    private final ObjectMapper objectMapper = new ObjectMapper();
    public EncryptionServiceImpl() throws Exception {
        this.rsaKeyPair = RSAUtil.generateRSAKeyPair();
    }

    @Override
    public ResponseEntity<?> encryptPayload(TransactionPayload payload) {
        Map<String, Object> response = new HashMap<>();
        try {
            String json = objectMapper.writeValueAsString(payload);
            SecretKey aesKey = AESUtil.generateAESKey();
            byte[] iv = new byte[12];
            new java.security.SecureRandom().nextBytes(iv);

            String encryptedData = AESUtil.encrypt(json, aesKey, iv);
            String encryptedKey = RSAUtil.encryptKey(aesKey.getEncoded(), rsaKeyPair.getPublic());

            response.put("status", "SUCCESS");
            response.put("encryptedData", encryptedData);
            response.put("encryptedKey", encryptedKey);
            response.put("iv", Base64.getEncoder().encodeToString(iv));

            logger.info("Payload encrypted successfully for transaction: {}", payload.getTransactionId());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Encryption failed: {}", e.getMessage());
            response.put("status", "ERROR");
            response.put("message", "Failed to encrypt payload");
            response.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Override
    public ResponseEntity<?> decryptPayload(Map<String, String> encryptedMap) {
        Map<String, Object> response = new HashMap<>();
        try {
            byte[] aesKeyBytes = RSAUtil.decryptKey(encryptedMap.get("encryptedKey"), rsaKeyPair.getPrivate());
            SecretKeySpec keySpec = new SecretKeySpec(aesKeyBytes, "AES");
            byte[] iv = Base64.getDecoder().decode(encryptedMap.get("iv"));

            String decrypted = AESUtil.decrypt(encryptedMap.get("encryptedData"), keySpec, iv);

            response.put("status", "SUCCESS");
            response.put("decryptedData", decrypted);
            logger.info("Decryption successful.");
            return ResponseEntity.ok(response);

        } catch (javax.crypto.AEADBadTagException e) {
            logger.warn("Tampering detected during AES-GCM decryption!");
            response.put("status", "ERROR");
            response.put("message", "Tampering detected: AES-GCM authentication failed.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception e) {
            logger.error("Decryption failed: {}", e.getMessage());
            response.put("status", "ERROR");
            response.put("message", "Failed to decrypt payload");
            response.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Override
    public ResponseEntity<?> processTransaction(TransactionPayload payload) {
        Map<String, Object> response = new HashMap<>();
        try {
            logger.info("Processing transaction: {}", payload.getTransactionId());
            String json = objectMapper.writeValueAsString(payload);

            SecretKey aesKey = AESUtil.generateAESKey();
            byte[] iv = new byte[12];
            new java.security.SecureRandom().nextBytes(iv);
            String encryptedData = AESUtil.encrypt(json, aesKey, iv);
            String encryptedKey = RSAUtil.encryptKey(aesKey.getEncoded(), rsaKeyPair.getPublic());
            byte[] aesKeyBytes = RSAUtil.decryptKey(encryptedKey, rsaKeyPair.getPrivate());
            SecretKeySpec keySpec = new SecretKeySpec(aesKeyBytes, "AES");
            String decrypted = AESUtil.decrypt(encryptedData, keySpec, iv);
            response.put("status", "SUCCESS");
            response.put("transactionId", payload.getTransactionId());
            response.put("decryptedData", decrypted);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Process transaction failed: {}", e.getMessage());
            response.put("status", "ERROR");
            response.put("message", "Transaction processing failed");
            response.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
