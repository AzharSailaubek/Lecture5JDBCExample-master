package com.company.controllers;

import com.company.models.Medicine;
import com.company.models.Sale;
import com.company.repositories.interfaces.IMedicineRepository;
import com.company.repositories.interfaces.ISaleRepository;

import java.util.List;

public class PharmacyController {
    private final IMedicineRepository medicineRepo;
    private final ISaleRepository saleRepo;

    public PharmacyController(IMedicineRepository medicineRepo, ISaleRepository saleRepo) {
        this.medicineRepo = medicineRepo;
        this.saleRepo = saleRepo;
    }

    public String addMedicine(String name, double price, String manufacturer) {
        boolean created = medicineRepo.createMedicine(new Medicine(name, price, manufacturer));
        return created ? "Medicine added!" : "Failed to add medicine!";
    }

    public String showAllMedicines() {
        List<Medicine> list = medicineRepo.getAllMedicines();
        StringBuilder sb = new StringBuilder();
        for (Medicine m : list) sb.append(m).append("\n");
        return sb.toString();
    }

    public String sellMedicine(int id, int quantity) {
        Medicine m = medicineRepo.getMedicine(id);
        if (m == null) return "Medicine not found!";
        double total = m.getPrice() * quantity;
        saleRepo.createSale(new Sale(id, quantity));
        return "Sold " + m.getName() + " | Total price: " + total;
    }
}
