package com.example.demo.Repo;

import com.example.demo.Model.DOCTOR;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class DoctorRepo {

    private List<DOCTOR> doctors = new ArrayList<>(List.of(
            new DOCTOR(1, "Cardiology", 5, 2)
    ));

    public List<DOCTOR> findAll() {
        System.out.println(doctors);
        return doctors;

    }

    public void save(DOCTOR doc) {
        doctors.add(doc);
    }

    public void deleteById(int id) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId() == id) {
                doctors.remove(i);
                return;
            }
        }
    }
}