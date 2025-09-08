package com.op_solutions.medical_history_api.service;

import java.util.List;

import com.op_solutions.medical_history_api.entity.Patient;

public interface PatientService {
	
	public String getServiceName();
	
	public int getServiceVersion();
	
	public String getServiceDescription();
	
	public List<Patient> getAllPatients();
	
	public Patient getPatientById(Long id);
	
	public Patient createPatient(Patient patient);
	
	public Patient updatePatient(Long id, Patient patient);
	
	public void deletePatient(Long id);
	
	public List<Patient> searchPatientsByName(String name);
	
	
	

}
