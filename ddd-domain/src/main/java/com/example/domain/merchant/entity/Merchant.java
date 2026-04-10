package com.example.domain.merchant.entity;

import lombok.Value;

import java.time.LocalDateTime;

@Value
public class Merchant {

    Long id;

    String merchantName;

    String contactName;

    String contactPhone;

    String contactEmail;

    String businessLicense;

    String address;

    MerchantStatus status;

    LocalDateTime createdAt;

    LocalDateTime updatedAt;

    public Merchant(String merchantName, String contactName, String contactPhone, String contactEmail, String businessLicense, String address) {
        this.id = null;
        this.merchantName = merchantName;
        this.contactName = contactName;
        this.contactPhone = contactPhone;
        this.contactEmail = contactEmail;
        this.businessLicense = businessLicense;
        this.address = address;
        this.status = MerchantStatus.PENDING_REVIEW;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

 

}
