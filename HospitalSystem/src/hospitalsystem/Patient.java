package hospitalsystem;

public class Patient {
    String id;
    String firstName;
    String lastName;
    int age;
    String gender;
    String diagnosis;

    public Patient(String id, String firstName, String lastName, int age, String gender, String diagnosis) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
    }

    public String fullName() {
        return (lastName + ", " + firstName).trim();
    }

    @Override
    public String toString() {
        return String.format("[ID: %s | Name: %s | Age: %d | Gender: %s | Diagnosis: %s]",
                id, fullName(), age, gender, diagnosis);
    }
}
