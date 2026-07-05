package com.hospital;

import com.hospital.service.AuthenticationService;
import com.hospital.service.PatientService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!AuthenticationService.login(sc)) {
            System.out.println("Invalid credentials.");
            return;
        }

        PatientService service = new PatientService();

        while (true) {
            System.out.println("\n1. Add Patient");
            System.out.println("2. View Patient");
            System.out.println("3. Update Disease");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> service.addPatient(sc);
                case 2 -> service.viewPatient(sc);
                case 3 -> service.updatePatient(sc);
                case 4 -> service.deletePatient(sc);
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}