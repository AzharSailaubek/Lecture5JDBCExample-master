package com.company.models;

import java.time.LocalDate;

public class Sale {
    private int id;
    private int medicineId;
    private int quantity;
    private LocalDate saleDate;

    public Sale(int medicineId, int quantity) {
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.saleDate = LocalDate.now();
    }

    public int getMedicineId() { return medicineId; }
    public int getQuantity() { return quantity; }
    public LocalDate getSaleDate() { return saleDate; }
}
