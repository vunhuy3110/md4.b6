package com.example.session06.service;

import com.example.session06.model.entity.Doctor;
import com.example.session06.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // Thêm bác sĩ
    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Xóa bác sĩ
    public void deleteDoctor(Long id) {

        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Doctor not found");
        }

        doctorRepository.deleteById(id);
    }

    // Cập nhật bác sĩ
    public Doctor updateDoctor(Long id, Doctor doctor) {

        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        existingDoctor.setDoctorCode(doctor.getDoctorCode());
        existingDoctor.setFullName(doctor.getFullName());
        existingDoctor.setSpecialization(doctor.getSpecialization());
        existingDoctor.setExperienceYears(doctor.getExperienceYears());

        return doctorRepository.save(existingDoctor);
    }

    // Hiển thị danh sách bác sĩ
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
}
