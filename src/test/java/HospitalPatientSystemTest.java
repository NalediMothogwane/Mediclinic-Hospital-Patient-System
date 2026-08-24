package com.mycompany.hospitalpatientsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalPatientSystemTest {

    @BeforeEach
    public void setUp() {
        HospitalPatientSystem.resetSystem();
    }

    // 1. Test registering a patient
    @Test
    public void testRegisterPatient() {

        boolean result =
                HospitalPatientSystem.registerPatient(
                        "P001",
                        "John",
                        "Doe",
                        30,
                        "Male",
                        "Flu",
                        PatientCategory.OUTPATIENT,
                        ""
                );

        assertTrue(result);

        assertEquals(
                1,
                HospitalPatientSystem.patientCount
        );

        assertEquals(
                "P001",
                HospitalPatientSystem.patients[0].getPatientID()
        );

        assertEquals(
                "John",
                HospitalPatientSystem.patients[0].firstName
        );

        assertEquals(
                "Doe",
                HospitalPatientSystem.patients[0].lastName
        );

        assertEquals(
                30,
                HospitalPatientSystem.patients[0].age
        );
    }

    // 2. Test searching for a patient
    @Test
    public void testSearchPatient() {

        HospitalPatientSystem.registerPatient(
                "P002",
                "Jane",
                "Smith",
                25,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT,
                ""
        );

        int position =
                HospitalPatientSystem.findPatient("P002");

        assertTrue(position >= 0);

        assertEquals(
                "P002",
                HospitalPatientSystem.patients[position]
                        .getPatientID()
        );

        assertEquals(
                "Jane",
                HospitalPatientSystem.patients[position].firstName
        );

        assertEquals(
                "Smith",
                HospitalPatientSystem.patients[position].lastName
        );
    }

    // 3. Test updating patient details
    @Test
    public void testUpdatePatient() {

        HospitalPatientSystem.registerPatient(
                "P003",
                "Mike",
                "Brown",
                40,
                "Male",
                "Asthma",
                PatientCategory.OUTPATIENT,
                ""
        );

        boolean result =
                HospitalPatientSystem.updatePatient(
                        "P003",
                        "Michael",
                        "Black",
                        41,
                        "Male",
                        "Pneumonia"
                );

        assertTrue(result);

        int position =
                HospitalPatientSystem.findPatient("P003");

        assertEquals(
                "Michael",
                HospitalPatientSystem.patients[position].firstName
        );

        assertEquals(
                "Black",
                HospitalPatientSystem.patients[position].lastName
        );

        assertEquals(
                41,
                HospitalPatientSystem.patients[position].age
        );

        assertEquals(
                "Male",
                HospitalPatientSystem.patients[position].gender
        );

        assertEquals(
                "Pneumonia",
                HospitalPatientSystem.patients[position]
                        .medicalCondition
        );
    }

    // 4. Test deleting a patient
    @Test
    public void testDeletePatient() {

        HospitalPatientSystem.registerPatient(
                "P004",
                "Anna",
                "Lee",
                35,
                "Female",
                "Diabetes",
                PatientCategory.OUTPATIENT,
                ""
        );

        boolean result =
                HospitalPatientSystem.deletePatient("P004");

        assertTrue(result);

        assertEquals(
                0,
                HospitalPatientSystem.patientCount
        );

        assertEquals(
                -1,
                HospitalPatientSystem.findPatient("P004")
        );
    }

    // 5. Test allocating a bed
    @Test
    public void testAllocateBed() {

        HospitalPatientSystem.registerPatient(
                "P005",
                "Sam",
                "Taylor",
                50,
                "Male",
                "Surgery",
                PatientCategory.INPATIENT,
                "Ward 1"
        );

        boolean result =
                HospitalPatientSystem.allocateBed(
                        "P005",
                        "B01"
                );

        assertTrue(result);

        int position =
                HospitalPatientSystem.findPatient("P005");

        assertTrue(position >= 0);

        Inpatient patient =
                (Inpatient) HospitalPatientSystem.patients[position];

        assertEquals(
                "B01",
                patient.getBedNumber()
        );

        assertEquals(
                "P005",
                HospitalPatientSystem.beds[0]
        );
    }

    // 6. Test releasing a bed
    @Test
    public void testReleaseBed() {

        HospitalPatientSystem.registerPatient(
                "P006",
                "Sarah",
                "Jones",
                45,
                "Female",
                "Operation",
                PatientCategory.INPATIENT,
                "Ward 1"
        );

        boolean allocated =
                HospitalPatientSystem.allocateBed(
                        "P006",
                        "B02"
                );

        assertTrue(allocated);

        boolean released =
                HospitalPatientSystem.releaseBed("B02");

        assertTrue(released);

        int position =
                HospitalPatientSystem.findPatient("P006");

        assertTrue(position >= 0);

        Inpatient patient =
                (Inpatient) HospitalPatientSystem.patients[position];

        assertEquals(
                "",
                patient.getBedNumber()
        );

        assertEquals(
                "",
                HospitalPatientSystem.beds[1]
        );
    }

    // 7. Test preventing duplicate Patient IDs
    @Test
    public void testPreventDuplicatePatientID() {

        boolean firstRegistration =
                HospitalPatientSystem.registerPatient(
                        "P007",
                        "Tom",
                        "White",
                        28,
                        "Male",
                        "Injury",
                        PatientCategory.OUTPATIENT,
                        ""
                );

        boolean secondRegistration =
                HospitalPatientSystem.registerPatient(
                        "P007",
                        "Lucy",
                        "Green",
                        22,
                        "Female",
                        "Checkup",
                        PatientCategory.OUTPATIENT,
                        ""
                );

        assertTrue(firstRegistration);

        assertFalse(secondRegistration);

        assertEquals(
                1,
                HospitalPatientSystem.patientCount
        );

        assertEquals(
                "Tom",
                HospitalPatientSystem.patients[0].firstName
        );
    }

    // 8. Test preventing allocation of an occupied bed
    @Test
    public void testPreventAllocatingOccupiedBed() {

        HospitalPatientSystem.registerPatient(
                "P008",
                "Peter",
                "Dube",
                45,
                "Male",
                "Injury",
                PatientCategory.INPATIENT,
                "Ward 1"
        );

        HospitalPatientSystem.registerPatient(
                "P009",
                "Mary",
                "Nkosi",
                38,
                "Female",
                "Illness",
                PatientCategory.INPATIENT,
                "Ward 1"
        );

        boolean firstAllocation =
                HospitalPatientSystem.allocateBed(
                        "P008",
                        "B03"
                );

        boolean secondAllocation =
                HospitalPatientSystem.allocateBed(
                        "P009",
                        "B03"
                );

        assertTrue(firstAllocation);

        assertFalse(secondAllocation);

        assertEquals(
                "P008",
                HospitalPatientSystem.beds[2]
        );
    }

    // 9. Test preventing bed allocation when all beds are occupied
    @Test
    public void testPreventBedAllocationWhenAllBedsAreOccupied() {

        // Register 21 inpatient patients
        for (int i = 1; i <= 21; i++) {

            String patientID = "P" + String.format("%03d", i);

            HospitalPatientSystem.registerPatient(
                    patientID,
                    "Patient",
                    "Test" + i,
                    30,
                    "Male",
                    "Checkup",
                    PatientCategory.INPATIENT,
                    "Ward 1"
            );
        }

        // Allocate all 20 available beds
        for (int i = 1; i <= 20; i++) {

            String patientID = "P" + String.format("%03d", i);
            String bedNumber = "B" + String.format("%02d", i);

            boolean result =
                    HospitalPatientSystem.allocateBed(
                            patientID,
                            bedNumber
                    );

            assertTrue(result);
        }

        // Verify that all 20 beds are occupied
        for (int i = 0; i < 20; i++) {

            assertFalse(
                    HospitalPatientSystem.beds[i].equals("")
            );
        }

        // Try to allocate a bed to the 21st patient
        boolean result =
                HospitalPatientSystem.allocateBed(
                        "P021",
                        "B01"
                );

        assertFalse(result);

        // Confirm that the 21st patient did not receive a bed
        int position =
                HospitalPatientSystem.findPatient("P021");

        assertTrue(position >= 0);

        Inpatient patient =
                (Inpatient) HospitalPatientSystem.patients[position];

        assertEquals(
                "",
                patient.getBedNumber()
        );
    }

    // 10. Test sorting patients by surname
    @Test
    public void testSortPatientsBySurname() {

        HospitalPatientSystem.registerPatient(
                "P012",
                "Zoe",
                "Zulu",
                25,
                "Female",
                "Flu",
                PatientCategory.OUTPATIENT,
                ""
        );

        HospitalPatientSystem.registerPatient(
                "P013",
                "Anna",
                "Adams",
                30,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT,
                ""
        );

        HospitalPatientSystem.registerPatient(
                "P014",
                "John",
                "Brown",
                35,
                "Male",
                "Asthma",
                PatientCategory.OUTPATIENT,
                ""
        );

        HospitalPatientSystem.sortBySurname();

        assertEquals(
                "Adams",
                HospitalPatientSystem.patients[0].lastName
        );

        assertEquals(
                "Brown",
                HospitalPatientSystem.patients[1].lastName
        );

        assertEquals(
                "Zulu",
                HospitalPatientSystem.patients[2].lastName
        );
    }

    // 11. Test sorting patients by Patient ID
    @Test
    public void testSortPatientsByPatientID() {

        HospitalPatientSystem.registerPatient(
                "P020",
                "John",
                "Brown",
                35,
                "Male",
                "Asthma",
                PatientCategory.OUTPATIENT,
                ""
        );

        HospitalPatientSystem.registerPatient(
                "P018",
                "Anna",
                "Adams",
                30,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT,
                ""
        );

        HospitalPatientSystem.registerPatient(
                "P019",
                "Zoe",
                "Zulu",
                25,
                "Female",
                "Flu",
                PatientCategory.OUTPATIENT,
                ""
        );

        HospitalPatientSystem.sortByPatientID();

        assertEquals(
                "P018",
                HospitalPatientSystem.patients[0].getPatientID()
        );

        assertEquals(
                "P019",
                HospitalPatientSystem.patients[1].getPatientID()
        );

        assertEquals(
                "P020",
                HospitalPatientSystem.patients[2].getPatientID()
        );
    }
}