package com.example.encryption.model;

import lombok.Data;

@Data
public class TransactionPayload {
    private String transactionId;
    private double amount;
    private String currency;
    private String merchantId;
    private Customer customer;

    @Data
    public static class Customer {
        private String name;
        private String mobile;
    }
}
