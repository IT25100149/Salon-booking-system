package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.Appointment;
import com.example.demo.entity.Customer;
import com.example.demo.repository.AppointmentRepository;
import com.example.demo.repository.CustomerRepository;

@Controller
public class DashboardController {

    private final CustomerRepository customerRepository;
    private final AppointmentRepository appointmentRepository;

    public DashboardController(
            CustomerRepository customerRepository,
            AppointmentRepository appointmentRepository) {

        this.customerRepository = customerRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/dashboard/{id}")
    public String dashboard(
            @PathVariable Long id,
            Model model) {

        Customer customer =
                customerRepository.findById(id).orElse(null);

        model.addAttribute("customer", customer);

        return "dashboard";
    }

    @GetMapping("/upcoming-appointments/{id}")
    public String upcomingAppointments(
            @PathVariable Long id,
            Model model) {

        List<Appointment> appointments =
                appointmentRepository.findByCustomerId(id);

        model.addAttribute("appointments", appointments);

        return "upcoming";
    }

    @GetMapping("/cancel-appointment/{id}")
    public String cancelAppointment(
            @PathVariable Long id) {

        appointmentRepository.deleteById(id);

        return "redirect:/";
    }
}