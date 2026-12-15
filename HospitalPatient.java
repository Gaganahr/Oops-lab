import java.io.*;
import java.util.*;

class PatientRecord<T1, T2> {
    ArrayList<T1> patientIDs = new ArrayList<>();
    ArrayList<T2> doctors = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        patientIDs.add(patientID);
        doctors.add(doctorAssigned);
        System.out.println("Patient record added successfully!");
    }

    void displayRecord() {
        System.out.println("\n--- Patient Records ---");

        for (int i = 0; i < patientIDs.size(); i++) {
            System.out.println("Patient ID: " + patientIDs.get(i));
            System.out.println("Doctor Assigned: " + doctors.get(i));
            System.out.println();
        }
    }
}

public class HospitalPatient {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<>();

        PatientRecord<String, String> p2 =
            new PatientRecord<>();

        System.out.println("--- Hospital Patient Record System ---");

        System.out.println("\nEnter details for Alphanumeric Patient ID:");
        System.out.print("Patient ID: ");
        String id1 = br.readLine();

        System.out.print("Doctor Name: ");
        String doctor1 = br.readLine();

        p1.addRecord(id1, doctor1);

        System.out.println("\nEnter details for Numeric Patient ID:");
        System.out.print("Patient ID: ");
        String id2 = br.readLine();

        System.out.print("Doctor Name: ");
        String doctor2 = br.readLine();

        p2.addRecord(id2, doctor2);

        System.out.println("\n=== All Patient Records ===");

        System.out.println("\nAlphanumeric Patient Records:");
        p1.displayRecord();

        System.out.println("Numeric Patient Records:");
        p2.displayRecord();
    }
}