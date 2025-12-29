package com.example.coursecrud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/ui/patients")
public class PatientUIController {

    @Autowired
    private PatientRepository patientRepository;

    // Show all patients
    @GetMapping
    public String getAllPatients(Model model) {
        model.addAttribute("patients", patientRepository.findAll());
        return "patients";
    }

    // Show form to add new patient
    @GetMapping("/new")
    public String showAddPatientForm(Model model) {
        model.addAttribute("patient", new Patient());
        model.addAttribute("today", LocalDate.now());
        return "add-patient";
    }

    // Save new patient
    @PostMapping
    public String savePatient(@ModelAttribute Patient patient) {
        if (patient.getRegistrationDate() == null) {
            patient.setRegistrationDate(LocalDate.now());
        }
        patientRepository.save(patient);
        return "redirect:/ui/patients";
    }

    // Show form to edit patient
    @GetMapping("/edit/{id}")
    public String showEditPatientForm(@PathVariable Long id, Model model) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid patient id: " + id));
        model.addAttribute("patient", patient);
        model.addAttribute("today", LocalDate.now());
        return "edit-patient";
    }

    // Update patient
    @PostMapping("/update/{id}")
    public String updatePatient(@PathVariable Long id, @ModelAttribute Patient patient) {
        patient.setId(id);
        patientRepository.save(patient);
        return "redirect:/ui/patients";
    }

    // Delete patient
    @GetMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientRepository.deleteById(id);
        return "redirect:/ui/patients";
    }
}