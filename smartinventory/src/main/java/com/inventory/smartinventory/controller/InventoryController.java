package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.InventoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", service.getProducts());
        return "index";
    }

    @PostMapping("/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam int quantity,
                             @RequestParam String expiry) {

        service.addProduct(name, quantity, LocalDate.parse(expiry));
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "redirect:/";
    }
}