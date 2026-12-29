package com.bankmange.bankManagement.dto;

import jakarta.validation.constraints.Positive;

public class Withdraw {

    @Positive(message = "Amount cannot be negativw")
    private double amount;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }



}
