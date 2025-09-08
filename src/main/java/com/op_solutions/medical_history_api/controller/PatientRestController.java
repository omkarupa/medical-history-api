package com.op_solutions.medical_history_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.op_solutions.medical_history_api.response.GenericResponse;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/patients")
public class PatientRestController {

    @GetMapping("/service-name")
    public GenericResponse<String> getServiceName(HttpServletRequest request) {
        return new GenericResponse<>("Service Name", "Medical History API");
    }

    @GetMapping("/service-version")
    public GenericResponse<Integer> getServiceVersion() {
        return GenericResponse.success(200, "Service Version", "Current API version", 1);
    }

    @GetMapping("/service-description")
    public GenericResponse<String> getServiceDescription() {
        return new GenericResponse<>("Service Description", "API for managing patient medical histories");
    }

    @GetMapping("/health-check")
    public GenericResponse<String> healthCheck() {
        return new GenericResponse<>("Health Check", "Service is up and running");
    }

    @GetMapping("/welcome")
    public GenericResponse<String> welcome() {
        return GenericResponse.success(200, "Welcome", "Welcome to the Medical History API", null);
    }

    @PostMapping("")
    public GenericResponse<String> createPatient() {
        return new GenericResponse<>("Create Patient", "Create Patient endpoint");
    }

    @GetMapping("/{id}")
    public GenericResponse<String> getPatientById(@PathVariable String id) {
        return new GenericResponse<>("Get Patient by ID", "Fetching details for patient ID: " + id);
    }

    @GetMapping("")
    public GenericResponse<String> getAllPatients() {
        return new GenericResponse<>("Get All Patients", "Returning list of all patients");
    }

    @PutMapping("/{id}")
    public GenericResponse<String> updatePatient(@PathVariable String id) {
        return new GenericResponse<>("Update Patient", "Updating patient ID: " + id);
    }
}
