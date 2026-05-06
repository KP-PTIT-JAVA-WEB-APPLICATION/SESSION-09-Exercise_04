package com.example.demo.controller;

import com.example.demo.model.SellerForm;
import com.example.demo.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("sellerForm")
public class SellerController {

    // Spring Core DI
    @Autowired
    private SellerService sellerService;

    // Khởi tạo form
    @ModelAttribute("sellerForm")
    public SellerForm initForm() {
        return new SellerForm();
    }

    // ===== STEP 1 =====
    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("sellerForm") SellerForm form,
                             @RequestParam String fullName,
                             @RequestParam String email) {

        form.setFullName(fullName);
        form.setEmail(email);

        return "redirect:/register/step2";
    }

    // ===== STEP 2 =====
    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("sellerForm") SellerForm form,
                             @RequestParam String shopName,
                             @RequestParam String address) {

        form.setShopName(shopName);
        form.setAddress(address);

        return "redirect:/register/step3";
    }

    // ===== STEP 3 =====
    @GetMapping("/step3")
    public String step3(@ModelAttribute("sellerForm") SellerForm form,
                        Model model) {

        model.addAttribute("form", form);
        return "step3";
    }

    // ===== COMPLETE =====
    @PostMapping("/complete")
    public String complete(@ModelAttribute("sellerForm") SellerForm form,
                           SessionStatus status) {

        // Gọi service (business logic)
        sellerService.save(form);

        // Dọn session (QUAN TRỌNG)
        status.setComplete();

        return "redirect:/success";
    }
}