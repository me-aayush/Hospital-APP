package com.example.demo.Service;

import com.example.demo.Model.DOCTOR;
import com.example.demo.Repo.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    DoctorRepo repo;

    public List<DOCTOR> getDoctors() {

       return repo.findAll();
    }

    public void addDoctor(DOCTOR doc) {
        repo.save(doc);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    
}
