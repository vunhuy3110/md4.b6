package com.example.session06.service;

import com.example.session06.model.entity.Patient;
import com.example.session06.repository.PatientRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Thêm bệnh nhân
    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Xóa bệnh nhân
    public void deletePatient(Long id) {

        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient not found");
        }

        patientRepository.deleteById(id);
    }

    // Tìm kiếm bệnh nhân có phân trang
    public Page<Patient> findAllAndSearch(
            Pageable pageable,
            String patientName) {

        if (patientName == null || patientName.trim().isEmpty()) {
            return patientRepository.findAll(pageable);
        }

        return patientRepository.findByFullNameContainingIgnoreCase(
                patientName,
                pageable
        );
    }

    // Phân trang và sắp xếp theo tên
    public Page<Patient> searchPatients(
            String patientName,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("fullName").ascending()
        );

        return findAllAndSearch(pageable, patientName);
    }
}
