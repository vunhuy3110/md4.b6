package com.example.session06.controller;

import com.example.session06.model.dto.PaginationResponse;
import com.example.session06.model.entity.Patient;
import com.example.session06.service.PatientService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // POST: Thêm bệnh nhân
    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(patientService.addPatient(patient));
    }

    // DELETE: Xóa bệnh nhân
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        return ResponseEntity.noContent().build();
    }

    // GET: Tìm kiếm và phân trang bệnh nhân
    @GetMapping("/search")
    public ResponseEntity<PaginationResponse<Patient>> searchPatients(
            @RequestParam(defaultValue = "") String patientName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<Patient> patientPage = patientService.searchPatients(
                patientName,
                page,
                size
        );

        PaginationResponse<Patient> response = new PaginationResponse<>(
                patientPage.getContent(),
                patientPage.getTotalPages(),
                patientPage.getTotalElements(),
                patientPage.getNumber()
        );

        return ResponseEntity.ok(response);
    }
}
