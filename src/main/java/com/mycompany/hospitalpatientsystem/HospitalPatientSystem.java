
package com.mycompany.hospitalpatientsystem;

import java.util.Scanner;

public class HospitalPatientSystem {

    // Patient array
    protected static Patient[] patients = new Patient[100];
    protected static int patientCount = 0;

    // Array for the 20 beds
    protected static String[] beds = new String[20];

    private static Scanner sc = new Scanner(System.in);

    // Reset the system for testing
    public static void resetSystem() {

        patients = new Patient[100];
        patientCount = 0;

        beds = new String[20];

        for (int i = 0; i < beds.length; i++) {
            beds[i] = "";
        }
    }

    // Find patient position using Patient ID
    public static int findPatient(String id) {

        for (int i = 0; i < patientCount; i++) {

            if (patients[i].getPatientID().equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

    // Register patient
    public static boolean registerPatient(String id, String firstName,
                                          String lastName, int age,
                                          String gender, String condition,
                                          PatientCategory category,
                                          String ward) {

        // Check for duplicate Patient ID
        if (findPatient(id) != -1) {

            System.out.println("Error: Duplicate Patient ID.");
            return false;
        }

        if (category == PatientCategory.INPATIENT) {

            patients[patientCount] = new Inpatient(
                    id,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition,
                    category,
                    ward,
                    ""
            );

        } else {

            patients[patientCount] = new Patient(
                    id,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition,
                    category
            );
        }

        patientCount++;

        System.out.println("Patient registered successfully.");

        return true;
    }

    
      
    // Update patient details
public static boolean updatePatient(String id,
                                    String newFirstName,
                                    String newLastName,
                                    int newAge,
                                    String newGender,
                                    String newCondition) {

    int position = findPatient(id);

    if (position != -1) {

        patients[position].firstName = newFirstName;
        patients[position].lastName = newLastName;
        patients[position].age = newAge;
        patients[position].gender = newGender;
        patients[position].medicalCondition = newCondition;

        System.out.println("Patient updated successfully.");

        return true;
    }

    System.out.println("Patient not found.");

    return false;
}


    // Delete patient
    public static boolean deletePatient(String id) {

        int position = findPatient(id);

        if (position == -1) {

            System.out.println("Patient not found.");

            return false;
        }

        // Move the patients after the deleted patient one position left
        for (int i = position; i < patientCount - 1; i++) {

            patients[i] = patients[i + 1];
        }

        patientCount--;

        System.out.println("Patient deleted successfully.");

        return true;
    }

    // Convert bed number to array position
    public static int getBedPosition(String bedNumber) {

        if (bedNumber.length() != 3) {
            return -1;
        }

        if (!bedNumber.substring(0, 1).equals("B")) {
            return -1;
        }

        int number = Integer.parseInt(bedNumber.substring(1));

        if (number < 1 || number > 20) {
            return -1;
        }

        return number - 1;
    }

    // Allocate a bed
    public static boolean allocateBed(String patientId,
                                      String bedNumber) {

        int patientPosition = findPatient(patientId);

        if (patientPosition == -1) {

            System.out.println("Patient not found.");

            return false;
        }

        if (!(patients[patientPosition] instanceof Inpatient)) {

            System.out.println(
                    "Only inpatient patients can be allocated a bed."
            );

            return false;
        }

        Inpatient inpatient =
                (Inpatient) patients[patientPosition];

        // Check whether patient already has a bed
        if (!inpatient.getBedNumber().equals("")) {

            System.out.println(
                    "Patient already has a bed."
            );

            return false;
        }

        int bedPosition = getBedPosition(bedNumber);

        if (bedPosition == -1) {

            System.out.println(
                    "Invalid bed number. Use B01 to B20."
            );

            return false;
        }

        // Check whether the bed is occupied
        if (!beds[bedPosition].equals("")) {

            System.out.println(
                    "Error: Bed already occupied."
            );

            return false;
        }

        // Check whether any bed is available
        boolean available = false;

        for (int i = 0; i < beds.length; i++) {

            if (beds[i].equals("")) {

                available = true;
                break;
            }
        }

        if (!available) {

            System.out.println(
                    "Error: No beds are available."
            );

            return false;
        }

        beds[bedPosition] = patientId;

        inpatient.setBedNumber(bedNumber);

        System.out.println("Bed allocated successfully.");

        return true;
    }

    // Release a bed
    public static boolean releaseBed(String bedNumber) {

        int bedPosition = getBedPosition(bedNumber);

        if (bedPosition == -1) {

            System.out.println(
                    "Invalid bed number. Use B01 to B20."
            );

            return false;
        }

        if (beds[bedPosition].equals("")) {

            System.out.println(
                    "Error: Bed is already available."
            );

            return false;
        }

        String patientId = beds[bedPosition];

        int patientPosition = findPatient(patientId);

        if (patientPosition != -1) {

            Inpatient inpatient =
                    (Inpatient) patients[patientPosition];

            inpatient.setBedNumber("");
        }

        beds[bedPosition] = "";

        System.out.println("Bed released successfully.");

        return true;
    }

    // Display all patients
    public static void displayAllPatients() {

        if (patientCount == 0) {

            System.out.println("No patients registered.");

            return;
        }

        for (int i = 0; i < patientCount; i++) {

            patients[i].displayDetails();

            System.out.println("-------------------------");
        }
    }

    // Display available beds
    public static void displayAvailableBeds() {

        System.out.println("Available Beds:");

        boolean found = false;

        for (int i = 0; i < beds.length; i++) {

            if (beds[i].equals("")) {

                if (i < 9) {
                    System.out.print("B0" + (i + 1) + " ");
                } else {
                    System.out.print("B" + (i + 1) + " ");
                }

                found = true;
            }
        }

        if (!found) {
            System.out.println("No available beds.");
        } else {
            System.out.println();
        }
    }

    // Display occupied beds
    public static void displayOccupiedBeds() {

        System.out.println("Occupied Beds:");

        boolean found = false;

        for (int i = 0; i < beds.length; i++) {

            if (!beds[i].equals("")) {

                if (i < 9) {
                    System.out.println(
                            "B0" + (i + 1) +
                            " - Patient ID: " + beds[i]
                    );
                } else {
                    System.out.println(
                            "B" + (i + 1) +
                            " - Patient ID: " + beds[i]
                    );
                }

                found = true;
            }
        }

        if (!found) {
            System.out.println("No occupied beds.");
        }
    }

    // Display the 4 x 5 ward layout
    public static void displayWardLayout() {

        System.out.println("\n--- Ward Layout ---");

        int count = 0;

        for (int i = 0; i < beds.length; i++) {

            if (i < 9) {

                System.out.print("B0" + (i + 1));

            } else {

                System.out.print("B" + (i + 1));
            }

            if (beds[i].equals("")) {

                System.out.print(" [Available]\t");

            } else {

                System.out.print(
                        " [" + beds[i] + "]\t"
                );
            }

            count++;

            if (count == 5) {

                System.out.println();

                count = 0;
            }
        }
    }

    // Display reports
    public static void reports() {

        int occupiedBeds = 0;

        for (int i = 0; i < beds.length; i++) {

            if (!beds[i].equals("")) {
                occupiedBeds++;
            }
        }

        int availableBeds = 20 - occupiedBeds;

        int occupancy = occupiedBeds * 100 / 20;

        System.out.println("\n--- Hospital Reports ---");

        System.out.println("\nAll Registered Patients:");
        displayAllPatients();

        System.out.println("\nAll Available Beds:");
        displayAvailableBeds();

        System.out.println("\nAll Occupied Beds:");
        displayOccupiedBeds();

        System.out.println(
                "\nTotal Registered Patients: " + patientCount
        );

        System.out.println(
                "Total Occupied Beds: " + occupiedBeds
        );

        System.out.println(
                "Total Available Beds: " + availableBeds
        );

        System.out.println(
                "Ward Occupancy: " + occupancy + " percent"
        );
    }

    // Sort patients by surname
    public static void sortBySurname() {

        for (int i = 0; i < patientCount - 1; i++) {

            for (int j = 0; j < patientCount - i - 1; j++) {

                if (patients[j].getLastName()
                        .compareToIgnoreCase(
                                patients[j + 1].getLastName()
                        ) > 0) {

                    Patient temp = patients[j];

                    patients[j] = patients[j + 1];

                    patients[j + 1] = temp;
                }
            }
        }
    }

    // Sort patients by Patient ID
    public static void sortByPatientID() {

        for (int i = 0; i < patientCount - 1; i++) {

            for (int j = 0; j < patientCount - i - 1; j++) {

                if (patients[j].getPatientID()
                        .compareToIgnoreCase(
                                patients[j + 1].getPatientID()
                        ) > 0) {

                    Patient temp = patients[j];

                    patients[j] = patients[j + 1];

                    patients[j + 1] = temp;
                }
            }
        }
    }

    // Main menu
    public static void main(String[] args) {

        resetSystem();

        int choice;

         do {

    System.out.println(
            "\n*** MEDICLINIC CITY HOSPITAL PATIENT SYSTEM ***"
    );

    System.out.println(
            "\n************ MAIN MENU ************"
    );

    System.out.println("1. Register Patient");
    System.out.println("2. Search Patient");
    System.out.println("3. Update Patient");
    System.out.println("4. Delete Patient");
    System.out.println("5. Display All Patients");
    System.out.println("6. Allocate Bed");
    System.out.println("7. Release Bed");
    System.out.println("8. Reports");
    System.out.println("9. Sort Patients");
    System.out.println("10. Display Ward Layout");
    System.out.println("0. Exit");

    System.out.print("Enter choice: ");

    choice = sc.nextInt();
    sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient ID: ");
                    String id = sc.nextLine();

                    System.out.print("First Name: ");
                    String firstName = sc.nextLine();

                    System.out.print("Last Name: ");
                    String lastName = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Medical Condition: ");
                    String condition = sc.nextLine();

                    System.out.print(
                            "Category (INPATIENT/OUTPATIENT/EMERGENCY): "
                    );

                    PatientCategory category =
                            PatientCategory.valueOf(
                                    sc.nextLine().toUpperCase()
                            );

                    String ward = "Ward 1";

                    registerPatient(
                            id,
                            firstName,
                            lastName,
                            age,
                            gender,
                            condition,
                            category,
                            ward
                    );

                    break;

                case 2:

                    System.out.print("Enter Patient ID: ");
                    id = sc.nextLine();

                    int position = findPatient(id);

                    if (position != -1) {

                        patients[position].displayDetails();

                    } else {

                        System.out.println("Patient not found.");
                    }

                    break;

                case 3:
                 

    System.out.print("Enter Patient ID: ");
    id = sc.nextLine();

    System.out.print("New First Name: ");
    firstName = sc.nextLine();

    System.out.print("New Last Name: ");
    lastName = sc.nextLine();

    System.out.print("New Age: ");
    int newAge = sc.nextInt();
    sc.nextLine();

    System.out.print("New Gender: ");
    String newGender = sc.nextLine();

    System.out.print("New Medical Condition: ");
    String newCondition = sc.nextLine();

    updatePatient(
            id,
            firstName,
            lastName,
            newAge,
            newGender,
            newCondition
    );

    break;

                case 4:

                    System.out.print("Enter Patient ID: ");
                    id = sc.nextLine();

                    deletePatient(id);

                    break;

                case 5:

                    displayAllPatients();

                    break;

                case 6:

                    System.out.print("Enter Patient ID: ");
                    id = sc.nextLine();

                    System.out.print(
                            "Enter Bed Number (B01-B20): "
                    );

                    String bed = sc.nextLine().toUpperCase();

                    allocateBed(id, bed);

                    break;

                case 7:

                    System.out.print(
                            "Enter Bed Number (B01-B20): "
                    );

                    bed = sc.nextLine().toUpperCase();

                    releaseBed(bed);

                    break;

                case 8:

                    reports();

                    break;

                case 9:

                    System.out.println("\n1. Sort by Surname");
                    System.out.println("2. Sort by Patient ID");
                    System.out.print("Enter choice: ");

                    int sortChoice = sc.nextInt();
                    sc.nextLine();

                    switch (sortChoice) {

                        case 1:

                            sortBySurname();
                            displayAllPatients();

                            break;

                        case 2:

                            sortByPatientID();
                            displayAllPatients();

                            break;

                        default:

                            System.out.println("Invalid choice.");
                    }

                    break;

                case 10:

                    displayWardLayout();

                    break;

                case 0:

                    System.out.println("Exiting system...");

                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }
}