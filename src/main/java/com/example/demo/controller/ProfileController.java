package com.example.demo.controller;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProfileController {

    private final CustomerRepository customerRepository;

    public ProfileController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/customer-profile/{id}")
    public String customerProfile(
            @PathVariable Long id,
            Model model) {

        Customer customer =
                customerRepository.findById(id).orElse(null);

        model.addAttribute("customer", customer);

        return "profile";
    }
}