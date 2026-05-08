package com.hospitalmanagement.service;

import java.util.List;
import com.hospitalmanagement.entity.User;
import com.hospitalmanagement.entity.Appointment;

public interface UserService {
    User findByEmail(String email);
    void saveUsers(User user);
    User checkUser(String email, String password);
    User getUserById(Long id);
    void saveAppointment(Appointment appointment);
    Appointment getAppointmentById(Long id);
    void deleteAppointment(Long id);
    List<Appointment> getAllAppointments();
    List<Appointment> getAppointmentsByUser(User user);
}