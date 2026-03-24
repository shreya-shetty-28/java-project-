
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.List;

import java.awt.GridLayout;
import javax.swing.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;

class Patient {
    int patientId;
    String name, gender, idCardNumber, phoneNumber, address;
    String partyId, partyName, partyNumber;
    int age, bedNumber;
    String assignedDoctor;

    public Patient(int patientId, String name, int age, String gender, String idCardNumber,
                   String phoneNumber, String address, String partyId,
                   String partyName, String partyNumber, int bedNumber,
                   String assignedDoctor) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.idCardNumber = idCardNumber;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.partyId = partyId;
        this.partyName = partyName;
        this.partyNumber = partyNumber;
        this.bedNumber = bedNumber;
        this.assignedDoctor = assignedDoctor;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientId +
                "\nName: " + name +
                "\nAge: " + age +
                "\nGender: " + gender +
                "\nID Card: " + idCardNumber +
                "\nPhone: " + phoneNumber +
                "\nAddress: " + address +
                "\nParty ID: " + partyId +
                "\nParty Name: " + partyName +
                "\nParty Number: " + partyNumber +
                "\nDoctor: " + assignedDoctor +
                "\nBed Number: " + bedNumber + "\n";
    }
}

class Doctor {
    String name, specialization;

    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public String toString() {
        return name + " (" + specialization + ")";
    }
}

public class EmergencyAdmissionSystemGUI {

    static Map<Integer, Patient> patientRecords = new HashMap<>();
    static List<Doctor> doctorList = new ArrayList<>();
    static Set<Integer> availableBeds = new LinkedHashSet<>();
    static int nextId = 1001;

    public static void main(String[] args) {

        initializeDoctors();
        initializeBeds(10);

        JFrame frame = new JFrame("Eminency Hospital - Admission System");
        frame.setSize(500, 450);
        frame.setLayout(new GridLayout(7, 1, 10, 10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton b1 = new JButton("Admit New Patient");
        JButton b2 = new JButton("View Patient by ID");
        JButton b3 = new JButton("View All Patients");
        JButton b4 = new JButton("Discharge Patient");
        JButton b5 = new JButton("Show Available Doctors");
        JButton b6 = new JButton("Show Bed Availability");

        frame.add(b1);
        frame.add(b2);
        frame.add(b3);
        frame.add(b4);
        frame.add(b5);
        frame.add(b6);

        // Button Actions
        b1.addActionListener(e -> admitPatient());
        b2.addActionListener(e -> viewPatientById());
        b3.addActionListener(e -> viewAllPatients());
        b4.addActionListener(e -> dischargePatient());
        b5.addActionListener(e -> showDoctors());
        b6.addActionListener(e -> showBeds());

        frame.setVisible(true);
    }

    private static void initializeDoctors() {
        doctorList.add(new Doctor("Dr. Meena Sharma", "Cardiologist"));
        doctorList.add(new Doctor("Dr. Rakesh Verma", "Neurologist"));
        doctorList.add(new Doctor("Dr. Priya Nair", "Pediatrician"));
        doctorList.add(new Doctor("Dr. Arjun Patel", "Orthopedic"));
        doctorList.add(new Doctor("Dr. Sanya Rao", "General Physician"));
    }

    private static void initializeBeds(int totalBeds) {
        for (int i = 1; i <= totalBeds; i++) availableBeds.add(i);
    }

    private static void admitPatient() {

        if (availableBeds.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No beds available!");
            return;
        }

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField gender = new JTextField();
        JTextField idCard = new JTextField();
        JTextField phone = new JTextField();
        JTextField address = new JTextField();
        JTextField partyId = new JTextField();
        JTextField partyName = new JTextField();
        JTextField partyNumber = new JTextField();

        Object[] fields = {
                "Name:", name,
                "Age:", age,
                "Gender:", gender,
                "ID Card Number:", idCard,
                "Phone:", phone,
                "Address:", address,
                "Party ID:", partyId,
                "Party Name:", partyName,
                "Party Number:", partyNumber
        };

        int option = JOptionPane.showConfirmDialog(null, fields,
                "Admit New Patient", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            int bedNumber = availableBeds.iterator().next();
            availableBeds.remove(bedNumber);

            Random rand = new Random();
            Doctor assignedDoctor = doctorList.get(rand.nextInt(doctorList.size()));

            Patient p = new Patient(
                    nextId, name.getText(),
                    Integer.parseInt(age.getText()),
                    gender.getText(),
                    idCard.getText(),
                    phone.getText(),
                    address.getText(),
                    partyId.getText(),
                    partyName.getText(),
                    partyNumber.getText(),
                    bedNumber,
                    assignedDoctor.name
            );

            patientRecords.put(nextId, p);

            JOptionPane.showMessageDialog(null,
                    "Patient admitted!\nPatient ID: " + nextId +
                            "\nDoctor: " + assignedDoctor +
                            "\nBed: " + bedNumber);

            nextId++;
        }
    }

    private static void viewPatientById() {
        String id = JOptionPane.showInputDialog("Enter Patient ID:");

        try {
            Patient p = patientRecords.get(Integer.parseInt(id));
            if (p == null)
                JOptionPane.showMessageDialog(null, "Patient not found!");
            else
                JOptionPane.showMessageDialog(null, p.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid ID!");
        }
    }

    private static void viewAllPatients() {
        if (patientRecords.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No patients admitted yet.");
            return;
        }

        StringBuilder list = new StringBuilder();
        for (Patient p : patientRecords.values()) list.append(p).append("\n");

        JTextArea area = new JTextArea(list.toString());
        area.setEditable(false);
        JScrollPane pane = new JScrollPane(area);

        JOptionPane.showMessageDialog(null, pane,
                "All Patients", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void dischargePatient() {
        String id = JOptionPane.showInputDialog("Enter Patient ID to discharge:");

        try {
            Patient p = patientRecords.remove(Integer.parseInt(id));
            if (p == null) {
                JOptionPane.showMessageDialog(null, "Patient not found!");
            } else {
                availableBeds.add(p.bedNumber);
                JOptionPane.showMessageDialog(null,
                        "Patient discharged.\nBed Released: " + p.bedNumber);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid ID!");
        }
    }

    private static void showDoctors() {
        StringBuilder d = new StringBuilder();
        for (Doctor doc : doctorList) d.append(doc).append("\n");

        JOptionPane.showMessageDialog(null, d.toString(),
                "Available Doctors", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showBeds() {
        JOptionPane.showMessageDialog(null,
                "Total Beds: 10" +
                        "\nAvailable Beds: " + availableBeds.size() +
                        "\nFree: " + availableBeds);
    }
}
