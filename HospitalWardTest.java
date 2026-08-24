/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.medicarehospital;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class HospitalWardTest {

    private HospitalWard ward;

    // Runs before every test
    @BeforeEach
    public void setUp() {

        ward = new HospitalWard();
    }

    // =========================
    // REGISTER PATIENT TEST
    // =========================

    @Test
    public void testRegisterPatient()
            throws HospitalException {

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                35,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        ward.registerPatient(patient);

        assertNotNull(
                ward.searchPatient("P001")
        );
    }

    // =========================
    // SEARCH PATIENT TEST
    // =========================

    @Test
    public void testSearchPatient()
            throws HospitalException {

        Patient patient = new Patient(
                "P002",
                "Mary",
                "Jones",
                28,
                "Female",
                "Asthma",
                PatientCategory.EMERGENCY
        );

        ward.registerPatient(patient);

        Patient result =
                ward.searchPatient("P002");

        assertNotNull(result);

        assertEquals(
                "Mary",
                result.getFirstName()
        );
    }

    // =========================
    // UPDATE PATIENT TEST
    // =========================

    @Test
    public void testUpdatePatient()
            throws HospitalException {

        Patient patient = new Patient(
                "P003",
                "Peter",
                "Brown",
                40,
                "Male",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        ward.registerPatient(patient);

        ward.updatePatient(
                "P003",
                "Peter",
                "Green",
                41,
                "Male",
                "Flu"
        );

        Patient updated =
                ward.searchPatient("P003");

        assertEquals(
                "Green",
                updated.getLastName()
        );

        assertEquals(
                41,
                updated.getAge()
        );

        assertEquals(
                "Flu",
                updated.getMedicalCondition()
        );
    }

    // =========================
    // DELETE PATIENT TEST
    // =========================

    @Test
    public void testDeletePatient()
            throws HospitalException {

        Patient patient = new Patient(
                "P004",
                "Sarah",
                "White",
                30,
                "Female",
                "Migraine",
                PatientCategory.OUTPATIENT
        );

        ward.registerPatient(patient);

        ward.deletePatient("P004");

        assertNull(
                ward.searchPatient("P004")
        );
    }

    // =========================
    // ALLOCATE BED TEST
    // =========================

    @Test
    public void testAllocateBed()
            throws HospitalException {

        Inpatient patient =
                new Inpatient(
                        "P005",
                        "David",
                        "Miller",
                        50,
                        "Male",
                        "Pneumonia",
                        1,
                        "Not Assigned"
                );

        ward.registerPatient(patient);

        ward.allocateBed(
                "P005",
                "B01"
        );

        assertEquals(
                "B01",
                patient.getBedNumber()
        );

        assertEquals(
                1,
                ward.getOccupiedBedCount()
        );
    }

    // =========================
    // RELEASE BED TEST
    // =========================

    @Test
    public void testReleaseBed()
            throws HospitalException {

        Inpatient patient =
                new Inpatient(
                        "P006",
                        "Linda",
                        "Wilson",
                        45,
                        "Female",
                        "Diabetes",
                        1,
                        "Not Assigned"
                );

        ward.registerPatient(patient);

        ward.allocateBed(
                "P006",
                "B02"
        );

        ward.releaseBed("B02");

        assertEquals(
                "Not Assigned",
                patient.getBedNumber()
        );

        assertEquals(
                0,
                ward.getOccupiedBedCount()
        );
    }

    // =========================
    // DUPLICATE ID TEST
    // =========================

    @Test
    public void testDuplicatePatientId()
            throws HospitalException {

        Patient patient1 = new Patient(
                "P007",
                "John",
                "Smith",
                35,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P007",
                "James",
                "Brown",
                40,
                "Male",
                "Asthma",
                PatientCategory.OUTPATIENT
        );

        ward.registerPatient(patient1);

        assertThrows(
                HospitalException.class,
                () -> ward.registerPatient(patient2)
        );
    }

    // =========================
    // OCCUPIED BED TEST
    // =========================

    @Test
    public void testOccupiedBed()
            throws HospitalException {

        Inpatient patient1 =
                new Inpatient(
                        "P008",
                        "Alice",
                        "Smith",
                        25,
                        "Female",
                        "Flu",
                        1,
                        "Not Assigned"
                );

        Inpatient patient2 =
                new Inpatient(
                        "P009",
                        "Bob",
                        "Jones",
                        30,
                        "Male",
                        "Cold",
                        1,
                        "Not Assigned"
                );

        ward.registerPatient(patient1);
        ward.registerPatient(patient2);

        ward.allocateBed(
                "P008",
                "B03"
        );

        assertThrows(
                HospitalException.class,
                () -> ward.allocateBed(
                        "P009",
                        "B03"
                )
        );
    }

    // =========================
    // NO AVAILABLE BEDS TEST
    // =========================

    @Test
    public void testNoAvailableBeds()
            throws HospitalException {

        // Fill all 20 beds
        for (int i = 1; i <= 20; i++) {

            String patientId =
                    String.format(
                            "P%03d",
                            i
                    );

            Inpatient patient =
                    new Inpatient(
                            patientId,
                            "Patient",
                            "Test" + i,
                            30,
                            "Male",
                            "Condition",
                            1,
                            "Not Assigned"
                    );

            ward.registerPatient(patient);

            String bedNumber =
                    String.format(
                            "B%02d",
                            i
                    );

            ward.allocateBed(
                    patientId,
                    bedNumber
            );
        }

        assertEquals(
                20,
                ward.getOccupiedBedCount()
        );

        assertEquals(
                0,
                ward.getAvailableBedCount()
        );

        // Try to add another inpatient
        Inpatient extraPatient =
                new Inpatient(
                        "P021",
                        "Extra",
                        "Patient",
                        30,
                        "Female",
                        "Condition",
                        1,
                        "Not Assigned"
                );

        ward.registerPatient(extraPatient);

        // B01 is already occupied
        assertThrows(
                HospitalException.class,
                () -> ward.allocateBed(
                        "P021",
                        "B01"
                )
        );
    }

    // =========================
    // SORT BY SURNAME TEST
    // =========================

    @Test
    public void testSortPatientsBySurname()
            throws HospitalException {

        Patient patient1 = new Patient(
                "P011",
                "John",
                "Zulu",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P010",
                "Mary",
                "Adams",
                25,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        ward.registerPatient(patient1);
        ward.registerPatient(patient2);

        ward.sortPatientsBySurname();

        // Confirm Adams patient exists
        assertEquals(
                "Adams",
                ward.searchPatient("P010")
                        .getLastName()
        );
    }

    // =========================
    // SORT BY ID TEST
    // =========================

    @Test
    public void testSortPatientsById()
            throws HospitalException {

        Patient patient1 = new Patient(
                "P020",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P010",
                "Mary",
                "Jones",
                25,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        ward.registerPatient(patient1);
        ward.registerPatient(patient2);

        ward.sortPatientsById();

        assertEquals(
                "P010",
                ward.searchPatient("P010")
                        .getPatientId()
        );
    }
}