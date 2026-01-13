package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Appointment;
import com.example.hospital_management_system.repository.AppointmentRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class AppointmentService {
    public static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private AppointmentRepo appointmentRepo;

    @Autowired
    private RestTemplate restTemplate;

    //private static final String WEBHOOK_URL = "https://your-webhook-url.com/appointment";

    private static final String WEBHOOK_URL = "https://webhook.site/9cd06936-4ac1-4d96-941e-8328cb75ca3c";

    public List<Appointment> getAllAppointments() {
        try {
            logger.info("getAllAppointments into service layer");
            return appointmentRepo.findAll();
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Appointment getAppointmentById(Long id) {
        try {
            System.out.println("getAppointmentById into service layer");
            return appointmentRepo.findById(id).orElse(null);
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Appointment createAppointment(Appointment appointment) {
        try {
            System.out.println("createAppointment into service layer");
            Appointment savedAppointment= appointmentRepo.save(appointment);

            // --- CALL WEBHOOK AFTER SUCCESSFUL SAVE ---
            sendWebhookNotification(savedAppointment);

            return appointment;
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private void sendWebhookNotification(Appointment appointment) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> payload = new HashMap<>();
            payload.put("message", "Appointment scheduled successfully");
            payload.put("appointmentId", appointment.getId());
            payload.put("patientId", appointment.getPatientId());
            payload.put("doctorId", appointment.getDoctorId());
            payload.put("date", appointment.getDate());
            payload.put("time", appointment.getTime());

            HttpEntity<Map<String, Object>> request =
                    new HttpEntity<>(payload, headers);

            restTemplate.postForObject(WEBHOOK_URL, request, String.class);

            System.out.println("Webhook triggered successfully!");

            logger.info("Webhook notification sent successfully");

        } catch (Exception e) {
            System.out.println("Webhook Error: " + e.getMessage());
        }
    }

    public void deleteAppointmentById(Long id) {
        try {
            logger.info("Deleting appointment with id: {}", id);
            appointmentRepo.deleteById(id);
        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public Appointment updateAppointmentById(Long id, Appointment updatedAppointment) {
        try {
            Optional<Appointment> existingAppointment = appointmentRepo.findById(id);

            if (existingAppointment.isPresent()) {
                Appointment a = existingAppointment.get();
                a.setDoctorId(updatedAppointment.getDoctorId());
                a.setPatientId(updatedAppointment.getPatientId());
                a.setDate(updatedAppointment.getDate());
                a.setTime(updatedAppointment.getTime());

                appointmentRepo.save(a);
                return updatedAppointment;
            } else {
                logger.info("Appointment not found with id: {}", id);
                return null;
            }

        } catch (Exception e) {
            System.out.println("Error msg: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
