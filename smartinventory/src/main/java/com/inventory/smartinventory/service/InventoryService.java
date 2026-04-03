package com.inventory.smartinventory.service;

import com.inventory.smartinventory.model.Product;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {

    private List<Product> products = new ArrayList<>();
    private int idCounter = 1;

    public InventoryService() {
        addProduct("Milk", 10, LocalDate.now().plusDays(2));
        addProduct("Bread", 5, LocalDate.now().plusDays(1));
        addProduct("Butter", 7, LocalDate.now().plusDays(5));
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(String name, int quantity, LocalDate expiryDate) {
        products.add(new Product(idCounter++, name, quantity, expiryDate));
    }

    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}
