# Prog1B_Assignment
MediCare Hospital Patient Admission System
Project Description

MediCare Hospital Patient Admission System is a simple Java console-based application developed for managing patient records and hospital beds.

The system is designed for one hospital ward containing 20 beds arranged in a 4 x 5 layout.

The application allows hospital staff to register patients, manage patient information, allocate beds to inpatients, release beds, and generate basic ward reports.

Features
Patient Management
Register a new patient
Search for a patient using Patient ID
Update patient details
Delete a patient
Display all registered patients
Prevent duplicate Patient IDs
Bed Management
Manage 20 hospital beds
Display the ward layout
Display available beds
Display occupied beds
Allocate beds to inpatients
Release beds
Prevent allocation of occupied beds
Prevent bed allocation when all beds are occupied
Outpatients and Emergency patients cannot be allocated beds
Patient Categories

The system uses an enum for the three patient categories:

Inpatient
Outpatient
Emergency

Inpatients extend the Patient class and include:

Ward Number
Bed Number
Reports

The system can display:

All registered patients
Available beds
Occupied beds
Total registered patients
Total occupied beds
Total available beds
Ward occupancy percentage
Sorting

Patients can be sorted by:

Patient ID
Surname
Unit Testing

JUnit tests are included to test:

Registering a patient
Searching for a patient
Updating patient details
Deleting a patient
Allocating a bed
Releasing a bed
Preventing duplicate Patient IDs
Preventing allocation of occupied beds
Preventing bed allocation when all beds are occupied
Sorting patients
Technologies Used
Java
NetBeans
Maven
JUnit 5
Project Structure
MediCareHospital
│
├── PatientCategory.java
├── Patient.java
├── Inpatient.java
├── Bed.java
├── HospitalWard.java
├── HospitalException.java
├── Main.java
│
└── HospitalWardTest.java
Java Concepts Used

The project demonstrates the following Java concepts:

Classes and objects
Constructors
Inheritance
Method overriding
super()
Encapsulation and information hiding
Enum
ArrayList
Two-dimensional arrays
Nested loops
Array length
Sorting
Exception handling
JUnit unit testing
How to Run
Open the project in NetBeans.
Allow Maven dependencies to load.
Right-click the project and select Clean and Build.
Right-click Main.java.
Select Run File.
Use the console menu to interact with the system.
