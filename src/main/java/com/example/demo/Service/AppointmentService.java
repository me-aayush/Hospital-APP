package com.example.demo.Service;

import com.example.demo.Model.DOCTOR;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {


    @Autowired
    DoctorService doctorService;


    public String bookAppointment(String specialization) {

        DOCTOR selectedDoctor = null;
        int minAppointments = Integer.MAX_VALUE;
        List<DOCTOR> allDoctors=  doctorService.getDoctors();

        for(DOCTOR doc:allDoctors) {
            if (doc.getSpecialization().equalsIgnoreCase(specialization)) {
                if (doc.getCurrentAppointments() < doc.getMaxPatients()
                        && doc.getCurrentAppointments() < minAppointments) {


                    minAppointments = doc.getCurrentAppointments();
                    selectedDoctor = doc;
                }
            }
        }
        if (selectedDoctor == null) {
            return "Booking REJECTED: No available doctors for specialization -> " + specialization;
        }

        selectedDoctor.setCurrentAppointments(selectedDoctor.getCurrentAppointments() + 1);
        doctorService.updating(selectedDoctor);
        return "Appointment BOOKED successfully with Id no. " + selectedDoctor.getId()
                + " | Specialization: " + selectedDoctor.getSpecialization()
                + " | Appointments: " + selectedDoctor.getCurrentAppointments()
                + "/" + selectedDoctor. getMaxPatients();
    }
    }

