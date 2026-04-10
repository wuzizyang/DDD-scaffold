package com.example.domain.merchant.entity;

public enum MerchantStatus {
    /**
     * 正常营业中
     */
    ACTIVE(1),

    /**
     * 待审核
     */
    PENDING_REVIEW(2),
    
    /**
     * 已停用
     */
    INACTIVE(3);

    private final int value;

    MerchantStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static MerchantStatus fromValue(int value) {
        for (MerchantStatus status : values()) {
            if (status.value == value) {
                return status;
            }
        }
        return null;
    }
}
