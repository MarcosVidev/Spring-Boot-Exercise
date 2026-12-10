package com.example.exercise.entities.enums;

public enum LoanStatus {
    ACTIVE(1),
    RETURNED(2),
    LATE(3);

    private int code;
    LoanStatus(int code) {
        this.code = code;
    }
    public int getCode() {
        return this.code;
    }
    public static LoanStatus valueOf(int code) {
        for (LoanStatus value : LoanStatus.values()) {
            if (value.getCode() == code) {
                return value;
            }
        }
        throw new IllegalArgumentException("No enum constant with code " + code);
    }
}
