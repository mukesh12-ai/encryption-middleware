package com.example.encryption.service;

import com.example.encryption.model.TransactionPayload;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EncryptionServiceImplTest {

    private EncryptionServiceImpl encryptionService;
    private TransactionPayload samplePayload;

    @BeforeEach
    void setUp() throws Exception {
        encryptionService = new EncryptionServiceImpl();

        // Create sample transaction payload
        samplePayload = new TransactionPayload();
        samplePayload.setTransactionId("TXN12345");
        samplePayload.setAmount(1500.75);
        samplePayload.setCurrency("INR");
        samplePayload.setMerchantId("MERCHANT001");

        TransactionPayload.Customer customer = new TransactionPayload.Customer();
        customer.setName("Asha");
        customer.setMobile("9876543210");
        samplePayload.setCustomer(customer);
    }

    @Test
    void testEncryptPayload_Success() {
        ResponseEntity<?> response = encryptionService.encryptPayload(samplePayload);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertNotNull(body);
        assertEquals("SUCCESS", body.get("status"));
        assertTrue(body.containsKey("encryptedData"));
        assertTrue(body.containsKey("encryptedKey"));
        assertTrue(body.containsKey("iv"));
    }

    @Test
    void testDecryptPayload_Success() throws Exception {
        // Encrypt first to get valid encrypted data
        ResponseEntity<?> encryptResponse = encryptionService.encryptPayload(samplePayload);
        Map<String, Object> encryptedData = (Map<String, Object>) encryptResponse.getBody();

        Map<String, String> requestMap = Map.of(
                "encryptedData", (String) encryptedData.get("encryptedData"),
                "encryptedKey", (String) encryptedData.get("encryptedKey"),
                "iv", (String) encryptedData.get("iv")
        );

        ResponseEntity<?> decryptResponse = encryptionService.decryptPayload(requestMap);
        assertEquals(200, decryptResponse.getStatusCodeValue());

        Map<String, Object> decryptedBody = (Map<String, Object>) decryptResponse.getBody();
        assertEquals("SUCCESS", decryptedBody.get("status"));
        assertTrue(((String) decryptedBody.get("decryptedData")).contains("TXN12345"));
    }

    @Test
    void testDecryptPayload_TamperedData() throws Exception {
        // Encrypt valid payload
        ResponseEntity<?> encryptResponse = encryptionService.encryptPayload(samplePayload);
        Map<String, Object> encryptedData = (Map<String, Object>) encryptResponse.getBody();

        // Modify encrypted data to simulate tampering
        String tamperedData = ((String) encryptedData.get("encryptedData")).substring(5) + "xyz";

        Map<String, String> tamperedRequest = Map.of(
                "encryptedData", tamperedData,
                "encryptedKey", (String) encryptedData.get("encryptedKey"),
                "iv", (String) encryptedData.get("iv")
        );

        ResponseEntity<?> response = encryptionService.decryptPayload(tamperedRequest);
        Map<String, Object> body = (Map<String, Object>) response.getBody();

        assertNotNull(body);
        assertEquals("ERROR", body.get("status"));
        assertTrue(((String) body.get("message")).contains("Tampering") ||
                ((String) body.get("message")).contains("Failed"));
    }

    @Test
    void testProcessTransaction_Success() {
        ResponseEntity<?> response = encryptionService.processTransaction(samplePayload);
        assertEquals(200, response.getStatusCodeValue());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertEquals("SUCCESS", body.get("status"));
        assertEquals("TXN12345", body.get("transactionId"));
        assertTrue(((String) body.get("decryptedData")).contains("TXN12345"));
    }

    @Test
    void testEncryptPayload_Failure() {
        // Pass a null payload to simulate failure
        ResponseEntity<?> response = encryptionService.encryptPayload(null);
        assertEquals(500, response.getStatusCodeValue());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertEquals("ERROR", body.get("status"));
        assertTrue(body.containsKey("message"));
    }
}
