package com.mycompany.hospitalpatientsystem;

public class Inpatient extends Patient {

    private String wardNumber;
    private String bedNumber;

    public Inpatient(String patientID, String firstName, String lastName,
                     int age, String gender, String medicalCondition,
                     PatientCategory category, String wardNumber,
                     String bedNumber) {

        super(patientID, firstName, lastName, age, gender,
              medicalCondition, category);

        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + bedNumber);
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }
}
