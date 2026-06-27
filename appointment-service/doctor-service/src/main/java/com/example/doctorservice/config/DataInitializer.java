package com.example.doctorservice.config;

import com.example.doctorservice.model.Doctor;
import com.example.doctorservice.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final DoctorRepository doctorRepository;

    @Override
    public void run(String... args) throws Exception {
        if (doctorRepository.count() == 0) {
            // Thêm dữ liệu mẫu
            Doctor doctor1 = new Doctor();
            doctor1.setName("Dr. Nguyễn Văn A");
            doctor1.setSpecialization("Nội khoa");
            doctor1.setExperienceYears(10);
            doctor1.setEmail("nguyenvana@hospital.com");
            doctor1.setStatus(true);

            Doctor doctor2 = new Doctor();
            doctor2.setName("Dr. Trần Thị B");
            doctor2.setSpecialization("Ngoại khoa");
            doctor2.setExperienceYears(8);
            doctor2.setEmail("tranthib@hospital.com");
            doctor2.setStatus(true);

            Doctor doctor3 = new Doctor();
            doctor3.setName("Dr. Lê Văn C");
            doctor3.setSpecialization("Nhi khoa");
            doctor3.setExperienceYears(5);
            doctor3.setEmail("levanc@hospital.com");
            doctor3.setStatus(true);

            doctorRepository.saveAll(List.of(doctor1, doctor2, doctor3));

            System.out.println("Đã thêm 3 bác sĩ mẫu vào database!");
        }
    }
}