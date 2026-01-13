package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Patient;
import com.example.hospital_management_system.repository.PatientRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private static final Logger logger= LoggerFactory.getLogger(PatientService.class);

    @Autowired
    PatientRepo patientRepo;

    public Page<Patient> getAllPatients(int page, int size){
        try{
            System.out.println("getAllPatients into service layer");
            logger.info("getAllPatients into service layer");
            //return patientRepo.findAll();
            Pageable pageable = PageRequest.of(page, size);
            return patientRepo.findAll(pageable);
        } catch (Exception e) {
            System.out.println("Error msg: "+ e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Patient getPatientById(Long id){
        try{
            System.out.println("getPatientById into service layer");
            Optional<Patient> patient= patientRepo.findById(id);
            return patientRepo.findById(id).orElse(null);
        } catch (Exception e) {
            System.out.println("Error msg: "+ e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Patient createPatient(Patient patient){
        try{
            logger.info("create patient into service layer");

            // Check if patient with same details exists
            Optional<Patient> existingPatient =
                    patientRepo.findByNameAndAgeAndGender(patient.getName(),patient.getAge(),patient.getGender());

            if(existingPatient.isPresent()){
                logger.warn("Duplicate patient found: {}", patient.getName());
                throw new RuntimeException("Patient already exists!");
            }

            patientRepo.save(patient);
            return patient;
        } catch (Exception e) {
            System.out.println("Error msg: "+ e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void deletePatientById(Long id){
        try{
            logger.info("Deleting the patient: {}", id);
            System.out.println("delete patient into service layer");
            patientRepo.deleteById(id);
        } catch (Exception e) {
            System.out.println("Error msg: "+ e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Patient updatePatientById(Long id, Patient updatedPatient){
        try{
            System.out.println("update patient into service layer");
            Optional<Patient> existingPatient= patientRepo.findById(id);

            if(existingPatient.isPresent()){
                Patient p= existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());
                patientRepo.save(p);
                return updatedPatient;
            }
            else{
                logger.info("Patient not found with id: {}", id);
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error msg: "+ e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
