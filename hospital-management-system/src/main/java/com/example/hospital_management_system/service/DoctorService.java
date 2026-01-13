package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Doctor;
import com.example.hospital_management_system.repository.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    public static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    DoctorRepo doctorRepo;

    public List<Doctor> getAllDoctors() {
        try {
            System.out.println("getAllDoctors into service layer");
            logger.info("Fetching all doctors");
            return doctorRepo.findAll();
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Doctor getDoctorById(Long id) {
        try {
            System.out.println("getDoctorById into service layer");
            return doctorRepo.findById(id).orElse(null);
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Doctor createDoctor(Doctor doctor) {
        try {
            System.out.println("create doctor into service layer");
            doctorRepo.save(doctor);
            return doctor;
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void deleteDoctorById(Long id) {
        try {
            logger.info("Deleting doctor with id: {}", id);
            doctorRepo.deleteById(id);
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Doctor updateDoctorById(Long id, Doctor updatedDoctor) {
        try {
            Optional<Doctor> existingDoctor = doctorRepo.findById(id);

            if (existingDoctor.isPresent()) {
                Doctor d = existingDoctor.get();
                d.setName(updatedDoctor.getName());
                d.setSpeciality(updatedDoctor.getSpeciality());
                doctorRepo.save(d);
                return updatedDoctor;
            } else {
                logger.info("Doctor not found with id: {}", id);
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
