package com.example.demo.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DOCTOR {


    int id;
    String specialization;
    int maxPatients;
    int currentAppointments;

}
