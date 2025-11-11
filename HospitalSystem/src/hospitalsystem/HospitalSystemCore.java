package hospitalsystem;

import java.util.*;
import java.io.*;

public class HospitalSystemCore {
    private HashTable byId = new HashTable(50);
    private PatientBST byName = new PatientBST();

    public boolean addPatient(Patient p) {
        if (byId.containsKey(p.id)) return false;
        byId.put(p.id, p);
        byName.insert(p);
        return true;
    }

    public Patient getPatientById(String id) {
        return byId.get(id);
    }

    public List<Patient> searchByName(String name) {
        return byName.findByName(name);
    }

    public boolean removeById(String id) {
        Patient p = byId.get(id);
        if (p == null) return false;
        byId.remove(id);
        byName.remove(p);
        return true;
    }

    public boolean editPatient(String id, String firstName, String lastName, int age, String gender, String diagnosis) {
        Patient old = byId.get(id);
        if (old == null) return false;
        byName.remove(old);
        Patient updated = new Patient(id, firstName, lastName, age, gender, diagnosis);
        byId.put(id, updated);
        byName.insert(updated);
        return true;
    }

    public List<Patient> listAllSorted() {
        return byName.inorder();
    }

    public void loadFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    String id = parts[0].trim();
                    String ln = parts[1].trim();
                    String fn = parts[2].trim();
                    int age = Integer.parseInt(parts[3].trim());
                    String gender = parts[4].trim();
                    String dx = parts[5].trim();
                    addPatient(new Patient(id, fn, ln, age, gender, dx));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Patient p : listAllSorted()) {
                pw.println(p.id + "," + p.lastName + "," + p.firstName + "," +
                           p.age + "," + p.gender + "," + p.diagnosis);
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}