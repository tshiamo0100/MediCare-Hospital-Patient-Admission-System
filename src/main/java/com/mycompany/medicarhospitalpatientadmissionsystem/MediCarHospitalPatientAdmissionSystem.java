/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.medicarhospitalpatientadmissionsystem;
   import java.util.Scanner;
/**
 *
 * @author leesq
 */
public class MediCarHospitalPatientAdmissionSystem {

    public static void main(String[] args) {
  
        HospitalManagementSystem system = new HospitalManagementSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MEDICARE HOSPITAL MANAGEMENT ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Allocate Bed");
            System.out.println("6. Release Bed");
            System.out.println("7. View Ward Layout");
            System.out.println("8. Generate Reports");
            System.out.println("9. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: "); String id = sc.nextLine();
                    System.out.print("Enter First Name: "); String fn = sc.nextLine();
                    System.out.print("Enter Last Name: "); String ln = sc.nextLine();
                    System.out.print("Enter Age: "); int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Gender: "); String gender = sc.nextLine();
                    System.out.print("Enter Condition: "); String cond = sc.nextLine();
                    System.out.print("Category (1: INPATIENT, 2: OUTPATIENT, 3: EMERGENCY): ");
                    int catChoice = sc.nextInt(); sc.nextLine();

                    Patient p;
                    if (catChoice == 1) {
                        p = new Inpatient(id, fn, ln, age, gender, cond, "W1", "Unassigned");
                    } else if (catChoice == 2) {
                        p = new Patient(id, fn, ln, age, gender, cond, PatientCategory.OUTPATIENT);
                    } else {
                        p = new Patient(id, fn, ln, age, gender, cond, PatientCategory.EMERGENCY);
                    }

                    if (system.registerPatient(p)) System.out.println("Patient registered successfully.");
                    else System.out.println("Error: Duplicate Patient ID.");
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    Patient found = system.searchPatient(sc.nextLine());
                    if (found != null) found.displayDetails();
                    else System.out.println("Patient not found.");
                    break;

                case 3:
                    System.out.print("Enter Patient ID: "); String uid = sc.nextLine();
                    System.out.print("New First Name: "); String ufn = sc.nextLine();
                    System.out.print("New Last Name: "); String uln = sc.nextLine();
                    System.out.print("New Age: "); int uage = sc.nextInt(); sc.nextLine();
                    System.out.print("New Gender: "); String ugen = sc.nextLine();
                    System.out.print("New Condition: "); String ucond = sc.nextLine();
                    if (system.updatePatient(uid, ufn, uln, uage, ugen, ucond)) System.out.println("Update successful.");
                    else System.out.println("Patient not found.");
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    if (system.deletePatient(sc.nextLine())) System.out.println("Patient deleted.");
                    else System.out.println("Patient not found.");
                    break;

                case 5:
                    System.out.print("Enter Patient ID: "); String aid = sc.nextLine();
                    System.out.print("Enter Bed Number (e.g. B01 to B20): "); String bed = sc.nextLine();
                    if (system.allocateBed(aid, bed)) System.out.println("Bed allocated.");
                    else System.out.println("Allocation failed (Invalid bed, occupied, or not an inpatient).");
                    break;

                case 6:
                    System.out.print("Enter Bed Number (e.g. B01): ");
                    if (system.releaseBed(sc.nextLine())) System.out.println("Bed released.");
                    else System.out.println("Release failed.");
                    break;

                case 7:
                    system.displayWardLayout();
                    break;

                case 8:
                    system.generateReports();
                    break;

                case 9:
                    System.out.println("Exiting application.");
                    return;
            }
        }
    }
}
    

