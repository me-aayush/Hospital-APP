package com.example.demo.Controller;

import com.example.demo.Model.DOCTOR;
import com.example.demo.Service.DoctorService;
import org.aspectj.lang.annotation.RequiredTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class DoctorController {

@Autowired
DoctorService service;

    @GetMapping("/AllDoctors")
    public List<DOCTOR>  GETTING()
    {
        return service.getDoctors();
    }
    @PostMapping("/addDoctors")
    public String ADDING(@RequestBody DOCTOR doc)
    {
        service.addDoctor(doc);
        return "added";
    }
    @DeleteMapping("DeleteDoctor/{id}")
    public String deletejob(@PathVariable int id)
    {
        service.delete(id);
        return "deleted";
    }
}
