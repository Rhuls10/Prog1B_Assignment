/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.medicarehospital;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Main {

    private static Scanner scanner =
            new Scanner(System.in);

    private static HospitalWard ward =
            new HospitalWard();

    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            choice = readInt(
                    "Enter your choice: "
            );

            try {

                switch (choice) {

                    case 1:
                        registerPatient();
                        break;

                    case 2:
                        searchPatient();
                        break;

                    case 3:
                        updatePatient();
                        break;

                    case 4:
                        deletePatient();
                        break;

                    case 5:
                        ward.displayAllPatients();
                        break;

                    case 6:
                        allocateBed();
                        break;

                    case 7:
                        releaseBed();
                        break;

                    case 8:
                        ward.displayWardLayout();
                        break;

                    case 9:
                        ward.displayAvailableBeds();
                        break;

                    case 10:
                        ward.displayOccupiedBeds();
                        break;

                    case 11:
                        ward.displayWardReport();
                        break;

                    case 12:
                        sortPatients();
                        break;

                    case 0:
                        System.out.println();
                        System.out.println(
                                "Thank you for using "
                                + "MediCare Hospital System."
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. "
                                + "Please try again."
                        );
                }

            } catch (HospitalException ex) {

                System.out.println();
                System.out.println(
                        "ERROR: "
                        + ex.getMessage()
                );

            } catch (IllegalStateException ex) {

                System.out.println();
                System.out.println(
                        "ERROR: "
                        + ex.getMessage()
                );
            }

        } while (choice != 0);

        scanner.close();
    }

    // =========================
    // MENU
    // =========================

    private static void displayMenu() {

        System.out.println();
        System.out.println(
                "========================================"
        );
        System.out.println(
                "       MEDICARE HOSPITAL SYSTEM"
        );
        System.out.println(
                "========================================");

        System.out.println(
                "1. Register Patient"
        );

        System.out.println(
                "2. Search Patient"
        );

        System.out.println(
                "3. Update Patient"
        );

        System.out.println(
                "4. Delete Patient"
        );

        System.out.println(
                "5. Display All Patients"
        );

        System.out.println(
                "6. Allocate Bed"
        );

        System.out.println(
                "7. Release Bed"
        );

        System.out.println(
                "8. Display Ward Layout"
        );

        System.out.println(
                "9. Display Available Beds"
        );

        System.out.println(
                "10. Display Occupied Beds"
        );

        System.out.println(
                "11. Generate Ward Report"
        );

        System.out.println(
                "12. Sort Patients"
        );

        System.out.println(
                "0. Exit"
        );

        System.out.println(
                "========================================"
        );
    }

    // =========================
    // REGISTER PATIENT
    // =========================

    private static void registerPatient()
            throws HospitalException {

        System.out.println();
        System.out.println(
                "========== REGISTER PATIENT =========="
        );

        String patientId =
                readString("Patient ID: ");

        String firstName =
                readString("First Name: ");

        String lastName =
                readString("Last Name: ");

        int age =
                readInt("Age: ");

        String gender =
                readString("Gender: ");

        String condition =
                readString(
                        "Medical Condition: "
                );

        PatientCategory category =
                readCategory();

        Patient patient;

        if (category ==
                PatientCategory.INPATIENT) {

            patient = new Inpatient(
                    patientId,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition,
                    1,
                    "Not Assigned"
            );

        } else {

            patient = new Patient(
                    patientId,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition,
                    category
            );
        }

        ward.registerPatient(patient);

        System.out.println();
        System.out.println(
                "Patient registered successfully."
        );
    }

    // =========================
    // SEARCH
    // =========================

    private static void searchPatient() {

        System.out.println();
        System.out.println(
                "========== SEARCH PATIENT =========="
        );

        String patientId =
                readString(
                        "Enter Patient ID: "
                );

        Patient patient =
                ward.searchPatient(patientId);

        if (patient == null) {

            System.out.println(
                    "Patient not found."
            );

        } else {

            System.out.println();
            System.out.println(
                    "Patient found:"
            );

            System.out.println(
                    "--------------------------------"
            );

            patient.displayDetails();
        }
    }

    // =========================
    // UPDATE
    // =========================

    private static void updatePatient()
            throws HospitalException {

        System.out.println();
        System.out.println(
                "========== UPDATE PATIENT =========="
        );

        String patientId =
                readString(
                        "Enter Patient ID: "
                );

        Patient patient =
                ward.searchPatient(patientId);

        if (patient == null) {

            throw new HospitalException(
                    "Patient not found."
            );
        }

        String firstName =
                readString(
                        "New First Name: "
                );

        String lastName =
                readString(
                        "New Last Name: "
                );

        int age =
                readInt(
                        "New Age: "
                );

        String gender =
                readString(
                        "New Gender: "
                );

        String condition =
                readString(
                        "New Medical Condition: "
                );

        ward.updatePatient(
                patientId,
                firstName,
                lastName,
                age,
                gender,
                condition
        );

        System.out.println();
        System.out.println(
                "Patient details updated successfully."
        );
    }

    // =========================
    // DELETE
    // =========================

    private static void deletePatient()
            throws HospitalException {

        System.out.println();
        System.out.println(
                "========== DELETE PATIENT =========="
        );

        String patientId =
                readString(
                        "Enter Patient ID: "
                );

        ward.deletePatient(patientId);

        System.out.println();
        System.out.println(
                "Patient deleted successfully."
        );
    }

    // =========================
    // ALLOCATE BED
    // =========================

    private static void allocateBed()
            throws HospitalException {

        System.out.println();
        System.out.println(
                "========== ALLOCATE BED =========="
        );

        String patientId =
                readString(
                        "Enter Inpatient ID: "
                );

        String bedNumber =
                readString(
                        "Enter Bed Number (B01-B20): "
                );

        ward.allocateBed(
                patientId,
                bedNumber
        );

        System.out.println();
        System.out.println(
                "Bed allocated successfully."
        );
    }

    // =========================
    // RELEASE BED
    // =========================

    private static void releaseBed()
            throws HospitalException {

        System.out.println();
        System.out.println(
                "========== RELEASE BED =========="
        );

        String bedNumber =
                readString(
                        "Enter Bed Number: "
                );

        ward.releaseBed(bedNumber);

        System.out.println();
        System.out.println(
                "Bed released successfully."
        );
    }

    // =========================
    // SORT
    // =========================

    private static void sortPatients() {

        System.out.println();
        System.out.println(
                "========== SORT PATIENTS =========="
        );

        System.out.println(
                "1. Sort by Surname"
        );

        System.out.println(
                "2. Sort by Patient ID"
        );

        int choice =
                readInt(
                        "Choose sorting option: "
                );

        if (choice == 1) {

            ward.sortPatientsBySurname();

            System.out.println(
                    "Patients sorted by surname."
            );

            ward.displayAllPatients();

        } else if (choice == 2) {

            ward.sortPatientsById();

            System.out.println(
                    "Patients sorted by Patient ID."
            );

            ward.displayAllPatients();

        } else {

            System.out.println(
                    "Invalid sorting option."
            );
        }
    }

    // =========================
    // CATEGORY
    // =========================

    private static PatientCategory readCategory() {

        while (true) {

            System.out.println();
            System.out.println(
                    "Patient Category:"
            );

            System.out.println(
                    "1. Inpatient"
            );

            System.out.println(
                    "2. Outpatient"
            );

            System.out.println(
                    "3. Emergency"
            );

            int choice =
                    readInt(
                            "Choose category: "
                    );

            switch (choice) {

                case 1:
                    return PatientCategory.INPATIENT;

                case 2:
                    return PatientCategory.OUTPATIENT;

                case 3:
                    return PatientCategory.EMERGENCY;

                default:
                    System.out.println(
                            "Invalid category. "
                            + "Please try again."
                    );
            }
        }
    }

    // =========================
    // READ INTEGER
    // =========================

    private static int readInt(
            String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine()
                );

            } catch (NumberFormatException ex) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }

    // =========================
    // READ STRING
    // =========================

    private static String readString(
            String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }
}