package com.hospitalmanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hospitalmanagement.entity.Appointment;
import com.hospitalmanagement.entity.User;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUser(User user);

}