/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.medicarehospital;

/**
 *
 * @author Student
 */
public class Bed {

    private String bedNumber;
    private boolean occupied;
    private Inpatient patient;

    // Constructor
    public Bed(String bedNumber) {

        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patient = null;
    }

    // Get Bed Number
    public String getBedNumber() {
        return bedNumber;
    }

    // Check whether bed is occupied
    public boolean isOccupied() {
        return occupied;
    }

    // Get patient assigned to bed
    public Inpatient getPatient() {
        return patient;
    }

    // Allocate bed
    public void allocateBed(Inpatient patient) {

        if (occupied) {

            throw new IllegalStateException(
                    "Bed " + bedNumber + " is already occupied."
            );
        }

        this.patient = patient;
        this.occupied = true;

        patient.setBedNumber(bedNumber);
    }

    // Release bed
    public void releaseBed() {

        if (!occupied) {

            throw new IllegalStateException(
                    "Bed " + bedNumber + " is already available."
            );
        }

        patient.setBedNumber("Not Assigned");

        this.patient = null;
        this.occupied = false;
    }

    // Display bed details
    public void displayBedDetails() {

        if (occupied) {

            System.out.println(
                    bedNumber
                    + " - OCCUPIED - "
                    + patient.getPatientId()
                    + " - "
                    + patient.getFirstName()
                    + " "
                    + patient.getLastName()
            );

        } else {

            System.out.println(
                    bedNumber + " - AVAILABLE"
            );
        }
    }
}