package com.example.demo.Controller;

import com.example.demo.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class AppointmentController {

    @Autowired
    AppointmentService appointmentService;
    @PostMapping("/Booking")
    public String bookAppointments(@RequestParam String specialization)
    {
        return appointmentService.bookAppointment(specialization);
    }


}
