package com.example.appointmentservice.model;

public class AppointmentRequest {
    private String patientName;
    private String doctorId;
    private String reason;
    private String appointmentDate;
    private String timeSlot;

    // Constructor mặc định
    public AppointmentRequest() {
    }

    // Constructor đầy đủ
    public AppointmentRequest(String patientName, String doctorId, String reason,
                              String appointmentDate, String timeSlot) {
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.reason = reason;
        this.appointmentDate = appointmentDate;
        this.timeSlot = timeSlot;
    }

    // Getters
    public String getPatientName() {
        return patientName;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getReason() {
        return reason;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    // Setters
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }
}