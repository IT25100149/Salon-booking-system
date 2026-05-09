package com.example.demo.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    boolean existsByDateAndTime(
            LocalDate date,
            LocalTime time);

    List<Appointment> findByCustomerId(Long customerId);
}