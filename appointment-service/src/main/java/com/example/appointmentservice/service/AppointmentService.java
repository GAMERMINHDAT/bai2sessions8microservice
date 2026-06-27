package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.ApiResponseError;
import com.example.appointmentservice.dto.AppointmentResponse;
import com.example.appointmentservice.model.AppointmentRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Service
public class AppointmentService {

    // Logger thủ công
    private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private RestTemplate restTemplate;

    private static final String DOCTOR_SERVICE_CB = "doctorServiceCB";

    @CircuitBreaker(name = DOCTOR_SERVICE_CB, fallbackMethod = "fallbackAddAppointment")
    public Object addAppointment(AppointmentRequest request) {
        log.info("Checking doctor availability for doctorId: {}", request.getDoctorId());

        try {
            String url = "http://localhost:8082/doctors/" + request.getDoctorId() + "/availability";
            Boolean isAvailable = restTemplate.getForObject(url, Boolean.class);

            if (Boolean.TRUE.equals(isAvailable)) {
                String appointmentId = UUID.randomUUID().toString();
                return new AppointmentResponse(
                        "Appointment booked successfully",
                        appointmentId,
                        request.getPatientName(),
                        request.getDoctorId(),
                        request.getAppointmentDate(),
                        "CONFIRMED"
                );
            } else {
                return new AppointmentResponse(
                        "Doctor is not available at the selected time",
                        null,
                        request.getPatientName(),
                        request.getDoctorId(),
                        request.getAppointmentDate(),
                        "REJECTED"
                );
            }
        } catch (Exception e) {
            log.error("Error calling doctor service: {}", e.getMessage());
            throw e;
        }
    }

    // Fallback method
    public ApiResponseError fallbackAddAppointment(AppointmentRequest request, Exception e) {
        log.error("Circuit Breaker OPEN! Doctor service is unavailable. Error: {}", e.getMessage());

        return new ApiResponseError(
                "Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây",
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                "Doctor Service Error"
        );
    }
}