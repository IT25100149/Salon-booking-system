package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Appointment;
import com.example.demo.repository.AppointmentRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment saveAppointment(Appointment appointment) {

        boolean exists = appointmentRepository.existsByDateAndTime(appointment.getDate(), appointment.getTime());
        if (exists) {
            throw new IllegalArgumentException("An appointment already exists for the given date and time.");
        }

        return appointmentRepository.save(appointment);
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    public Appointment updateAppointment(
        Long id,
        Appointment appointmentDetails) {

    Appointment appointment =
            appointmentRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Appointment not found"));

    appointment.setDate(appointmentDetails.getDate());
    appointment.setTime(appointmentDetails.getTime());
    appointment.setStatus(appointmentDetails.getStatus());
    appointment.setCustomer(appointmentDetails.getCustomer());

    return appointmentRepository.save(appointment);
}

}
