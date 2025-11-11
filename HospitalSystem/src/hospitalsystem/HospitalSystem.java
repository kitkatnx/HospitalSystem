package hospitalsystem;

import java.util.*;

public class HospitalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalSystemCore system = new HospitalSystemCore();
        String filename = "patients.txt";

        system.loadFromFile(filename);

        int choice;
        do {
            System.out.println("\nHOSPITAL PATIENT RECORD SYSTEM");
            System.out.println("[1] Add Patient");
            System.out.println("[2] Search Patient by ID");
            System.out.println("[3] Search Patient by Name");
            System.out.println("[4] Remove Patient by ID");
            System.out.println("[5] Edit Patient");
            System.out.println("[6] List All Patients (Sorted by Last Name)");
            System.out.println("[0] Save and Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter First Name: ");
                    String fn = sc.nextLine();
                    System.out.print("Enter Last Name: ");
                    String ln = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender (M/F): ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Diagnosis: ");
                    String dx = sc.nextLine();
                    Patient newP = new Patient(id, fn, ln, age, gender, dx);
                    if (system.addPatient(newP))
                        System.out.println("Patient added successfully.");
                    else
                        System.out.println("Patient ID already exists.");
                    break;

                case 2:
                    System.out.print("Enter Patient ID to search: ");
                    String sid = sc.nextLine();
                    Patient p = system.getPatientById(sid);
                    if (p != null) System.out.println(p);
                    else System.out.println("No patient found with that ID.");
                    break;

                case 3:
                    System.out.print("Enter first name or last name to search: ");
                    String name = sc.nextLine();
                    List<Patient> list = system.searchByName(name);
                    if (list.isEmpty())
                        System.out.println("No patient found with that name.");
                    else
                        list.forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Enter Patient ID to remove: ");
                    String rid = sc.nextLine();
                    if (system.removeById(rid))
                        System.out.println("Patient removed successfully.");
                    else
                        System.out.println("No patient found with that ID.");
                    break;

                case 5:
                    System.out.print("Enter Patient ID to edit: ");
                    String eid = sc.nextLine();
                    Patient ep = system.getPatientById(eid);
                    if (ep == null) {
                        System.out.println("No patient found with that ID.");
                        break;
                    }
                    System.out.println("Leave blank to keep current value.");
                    System.out.print("Last Name (" + ep.lastName + "): ");
                    String enl = sc.nextLine();
                    if (enl.isEmpty()) enl = ep.lastName;
                    System.out.print("First Name (" + ep.firstName + "): ");
                    String enf = sc.nextLine();
                    if (enf.isEmpty()) enf = ep.firstName;
                    System.out.print("Age (" + ep.age + "): ");
                    String ea = sc.nextLine();
                    int eage = ea.isEmpty() ? ep.age : Integer.parseInt(ea);
                    System.out.print("Gender (" + ep.gender + "): ");
                    String eg = sc.nextLine();
                    if (eg.isEmpty()) eg = ep.gender;
                    System.out.print("Diagnosis (" + ep.diagnosis + "): ");
                    String edx = sc.nextLine();
                    if (edx.isEmpty()) edx = ep.diagnosis;
                    system.editPatient(eid, enf, enl, eage, eg, edx);
                    system.saveToFile(filename);
                    System.out.println("Patient information updated.");
                    System.out.println("\nUpdated Patient List:");
                    for (Patient pat : system.listAllSorted())
                        System.out.println(pat);
                    break;

                case 6:
                    System.out.println("\nPatient List (Sorted by Last Name):");
                    for (Patient pat : system.listAllSorted())
                        System.out.println(pat);
                    break;

                case 0:
                    system.saveToFile(filename);
                    System.out.println("All records saved to " + filename);
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }
}
