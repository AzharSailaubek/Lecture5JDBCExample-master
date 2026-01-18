package com.company;

import com.company.controllers.PharmacyController;

import java.util.Scanner;

public class MyApplication {
    private final PharmacyController controller;
    private final Scanner scanner = new Scanner(System.in);

    public MyApplication(PharmacyController controller) {
        this.controller = controller;
    }

    private void menu() {
        System.out.println("""
                1. Add medicine
                2. Show all medicines
                3. Sell medicine
                0. Exit
                """);
        System.out.print("Choose option: ");
    }

    public void start() {
        while (true) {
            menu();
            int option = scanner.nextInt();
            switch (option) {
                case 1 -> addMedicineMenu();
                case 2 -> System.out.println(controller.showAllMedicines());
                case 3 -> sellMedicineMenu();
                default -> { return; }
            }
        }
    }

    private void addMedicineMenu() {
        System.out.print("Name: ");
        String name = scanner.next();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        System.out.print("Manufacturer: ");
        String manu = scanner.next();
        System.out.println(controller.addMedicine(name, price, manu));
    }

    private void sellMedicineMenu() {
        System.out.print("Medicine ID: ");
        int id = scanner.nextInt();
        System.out.print("Quantity: ");
        int qty = scanner.nextInt();
        System.out.println(controller.sellMedicine(id, qty));
    }
}
