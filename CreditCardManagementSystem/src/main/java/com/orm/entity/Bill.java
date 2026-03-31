package com.orm.entity;

import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int billId;

    @NotNull(message = "Card ID required")
    private int cardId;

    @Min(value = 1, message = "Total amount must be greater than 0")
    private double totalAmount;

    @NotNull(message = "Bill date required")
    private Date billDate;

    @NotNull(message = "Due date required")
    private Date dueDate;
}