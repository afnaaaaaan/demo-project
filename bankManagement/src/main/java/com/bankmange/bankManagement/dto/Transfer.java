package com.bankmange.bankManagement.dto;

import jakarta.validation.constraints.Positive;

public class Transfer {
    @Positive(message = "Amount cannot be negative")
    private double amount;

    private int acNum;

    public int getAcNum() {
        return acNum;
    }

    public void setAcNum(int acNum) {
        this.acNum = acNum;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
