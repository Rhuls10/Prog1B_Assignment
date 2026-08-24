/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.medicarehospital;

import java.util.ArrayList;
import java.util.Comparator;

/**
 *
 * @author Student
 */
public class HospitalWard {

    // 4 x 5 two-dimensional array
    private Bed[][] beds;

    // ArrayList for storing patients
    private ArrayList<Patient> patients;

    // Constructor
    public HospitalWard() {

        beds = new Bed[4][5];
        patients = new ArrayList<>();

        initializeBeds();
    }

    // Initialize all 20 beds
    private void initializeBeds() {

        int bedNumber = 1;

        for (int row = 0; row < beds.length; row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                String bedId =
                        String.format("B%02d", bedNumber);

                beds[row][column] =
                        new Bed(bedId);

                bedNumber++;
            }
        }
    }

    // =========================
    // PATIENT MANAGEMENT
    // =========================

    // Register patient
    public void registerPatient(Patient patient)
            throws HospitalException {

        if (patient == null) {

            throw new HospitalException(
                    "Patient cannot be null."
            );
        }

        // Prevent duplicate Patient IDs
        if (searchPatient(patient.getPatientId()) != null) {

            throw new HospitalException(
                    "Patient ID already exists: "
                    + patient.getPatientId()
            );
        }

        patients.add(patient);
    }

    // Search patient by Patient ID
    public Patient searchPatient(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId()
                    .equalsIgnoreCase(patientId)) {

                return patient;
            }
        }

        return null;
    }

    // Update patient
    public void updatePatient(
            String patientId,
            String firstName,
            String lastName,
            int age,
            String gender,
            String medicalCondition)
            throws HospitalException {

        Patient patient =
                searchPatient(patientId);

        if (patient == null) {

            throw new HospitalException(
                    "Patient not found: "
                    + patientId
            );
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(
                medicalCondition
        );
    }

    // Delete patient
    public void deletePatient(String patientId)
            throws HospitalException {

        Patient patient =
                searchPatient(patientId);

        if (patient == null) {

            throw new HospitalException(
                    "Patient not found: "
                    + patientId
            );
        }

        // Do not allow an inpatient with an assigned
        // bed to be deleted
        if (patient instanceof Inpatient) {

            Inpatient inpatient =
                    (Inpatient) patient;

            if (!inpatient.getBedNumber()
                    .equalsIgnoreCase("Not Assigned")) {

                throw new HospitalException(
                        "Cannot delete an inpatient "
                        + "while a bed is assigned."
                );
            }
        }

        patients.remove(patient);
    }

    // Display all registered patients
    public void displayAllPatients() {

        if (patients.isEmpty()) {

            System.out.println(
                    "No patients registered."
            );

            return;
        }

        System.out.println();
        System.out.println(
                "========== ALL PATIENTS =========="
        );

        for (Patient patient : patients) {

            System.out.println(
                    "----------------------------------"
            );

            patient.displayDetails();
        }

        System.out.println(
                "----------------------------------"
        );
    }

    // =========================
    // BED MANAGEMENT
    // =========================

    // Find a bed
    private Bed findBed(String bedNumber) {

        for (int row = 0; row < beds.length; row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                if (beds[row][column]
                        .getBedNumber()
                        .equalsIgnoreCase(bedNumber)) {

                    return beds[row][column];
                }
            }
        }

        return null;
    }

    // Allocate bed
    public void allocateBed(
            String patientId,
            String bedNumber)
            throws HospitalException {

        Patient patient =
                searchPatient(patientId);

        // Patient must exist
        if (patient == null) {

            throw new HospitalException(
                    "Patient not found: "
                    + patientId
            );
        }

        // Only inpatient can receive a bed
        if (!(patient instanceof Inpatient)) {

            throw new HospitalException(
                    "Only Inpatients may be allocated "
                    + "a hospital bed."
            );
        }

        Inpatient inpatient =
                (Inpatient) patient;

        // Patient cannot have two beds
        if (!inpatient.getBedNumber()
                .equalsIgnoreCase("Not Assigned")) {

            throw new HospitalException(
                    "This patient already has a bed."
            );
        }

        Bed bed = findBed(bedNumber);

        // Check valid bed
        if (bed == null) {

            throw new HospitalException(
                    "Invalid bed number: "
                    + bedNumber
            );
        }

        // Check occupied bed
        if (bed.isOccupied()) {

            throw new HospitalException(
                    "Bed " + bedNumber
                    + " is already occupied."
            );
        }

        // Allocate
        bed.allocateBed(inpatient);
    }

    // Release bed
    public void releaseBed(String bedNumber)
            throws HospitalException {

        Bed bed = findBed(bedNumber);

        if (bed == null) {

            throw new HospitalException(
                    "Invalid bed number: "
                    + bedNumber
            );
        }

        if (!bed.isOccupied()) {

            throw new HospitalException(
                    "Bed " + bedNumber
                    + " is already available."
            );
        }

        bed.releaseBed();
    }

    // Display complete 4 x 5 ward layout
    public void displayWardLayout() {

        System.out.println();
        System.out.println(
                "=============== WARD LAYOUT ==============="
        );

        for (int row = 0; row < beds.length; row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                Bed bed = beds[row][column];

                if (bed.isOccupied()) {

                    System.out.print(
                            "["
                            + bed.getBedNumber()
                            + ": OCCUPIED] "
                    );

                } else {

                    System.out.print(
                            "["
                            + bed.getBedNumber()
                            + ": AVAILABLE] "
                    );
                }
            }

            System.out.println();
        }

        System.out.println(
                "============================================"
        );
    }

    // Display available beds
    public void displayAvailableBeds() {

        System.out.println();
        System.out.println(
                "========== AVAILABLE BEDS =========="
        );

        boolean found = false;

        for (int row = 0; row < beds.length; row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                Bed bed = beds[row][column];

                if (!bed.isOccupied()) {

                    System.out.println(
                            bed.getBedNumber()
                    );

                    found = true;
                }
            }
        }

        if (!found) {

            System.out.println(
                    "No beds are available."
            );
        }
    }

    // Display occupied beds
    public void displayOccupiedBeds() {

        System.out.println();
        System.out.println(
                "========== OCCUPIED BEDS =========="
        );

        boolean found = false;

        for (int row = 0; row < beds.length; row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                Bed bed = beds[row][column];

                if (bed.isOccupied()) {

                    System.out.println(
                            bed.getBedNumber()
                            + " - "
                            + bed.getPatient()
                                    .getPatientId()
                            + " - "
                            + bed.getPatient()
                                    .getFirstName()
                            + " "
                            + bed.getPatient()
                                    .getLastName()
                    );

                    found = true;
                }
            }
        }

        if (!found) {

            System.out.println(
                    "No beds are occupied."
            );
        }
    }

    // =========================
    // REPORTS
    // =========================

    // Total registered patients
    public int getTotalPatients() {

        return patients.size();
    }

    // Total occupied beds
    public int getOccupiedBedCount() {

        int count = 0;

        for (int row = 0; row < beds.length; row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                if (beds[row][column]
                        .isOccupied()) {

                    count++;
                }
            }
        }

        return count;
    }

    // Total available beds
    public int getAvailableBedCount() {

        return 20 - getOccupiedBedCount();
    }

    // Ward occupancy percentage
    public double getOccupancyPercentage() {

        return (getOccupiedBedCount()
                / 20.0) * 100;
    }

    // Display ward report
    public void displayWardReport() {

        System.out.println();
        System.out.println(
                "======================================"
        );
        System.out.println(
                "          MEDICARE WARD REPORT"
        );
        System.out.println(
                "======================================"
        );

        System.out.println(
                "Total Registered Patients: "
                + getTotalPatients()
        );

        System.out.println(
                "Total Occupied Beds: "
                + getOccupiedBedCount()
        );

        System.out.println(
                "Total Available Beds: "
                + getAvailableBedCount()
        );

        System.out.printf(
                "Ward Occupancy: %.2f%%%n",
                getOccupancyPercentage()
        );

        System.out.println(
                "======================================"
        );
    }

    // =========================
    // SORTING
    // =========================

    // Sort by surname
    public void sortPatientsBySurname() {

        patients.sort(
                Comparator.comparing(
                        Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }

    // Sort by Patient ID
    public void sortPatientsById() {

        patients.sort(
                Comparator.comparing(
                        Patient::getPatientId,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }
}