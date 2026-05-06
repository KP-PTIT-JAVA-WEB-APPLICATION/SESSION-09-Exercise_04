package com.example.demo.service;

import com.example.demo.model.SellerForm;
import org.springframework.stereotype.Service;

@Service
public class SellerService {

    public void save(SellerForm form) {
        // Giả lập lưu DB
        System.out.println("=== SAVE SELLER ===");
        System.out.println("Name: " + form.getFullName());
        System.out.println("Email: " + form.getEmail());
        System.out.println("Shop: " + form.getShopName());
        System.out.println("Address: " + form.getAddress());
    }
}