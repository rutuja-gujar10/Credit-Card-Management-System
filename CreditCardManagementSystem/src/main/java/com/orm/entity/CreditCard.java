package com.orm.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cardId;

    @NotBlank(message="Card number cannot be empty")
    private String cardNumber;

    @Min(value=1000, message="Credit limit must be at least 1000")
    private double creditLimit;

    @Min(value=0, message="Available limit cannot be negative")
    private double availableLimit;

    @NotNull(message="Customer ID required")
    private int customerId;
}