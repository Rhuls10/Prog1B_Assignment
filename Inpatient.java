/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicarehospital;

/**
 *
 * @author Student
 */
public class Inpatient extends Patient {

    private int wardNumber;
    private String bedNumber;

    // Constructor
    public Inpatient(String patientId,
            String firstName,
            String lastName,
            int age,
            String gender,
            String medicalCondition,
            int wardNumber,
            String bedNumber) {

        // Call superclass constructor
        super(patientId,
                firstName,
                lastName,
                age,
                gender,
                medicalCondition,
                PatientCategory.INPATIENT);

        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Get Ward Number
    public int getWardNumber() {
        return wardNumber;
    }

    // Set Ward Number
    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    // Get Bed Number
    public String getBedNumber() {
        return bedNumber;
    }

    // Set Bed Number
    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    // Override displayDetails()
    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + bedNumber);
    }
}
