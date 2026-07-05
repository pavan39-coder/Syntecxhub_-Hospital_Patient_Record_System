package com.hospital.service;

import com.hospital.config.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class PatientService {

    public void addPatient(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Gender: ");
            String gender = sc.nextLine();

            String sql = "INSERT INTO patients(name,age,gender) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.executeUpdate();

            int generatedId = -1;
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    generatedId = generatedKeys.getInt(1);
                }
            }

            if (generatedId <= 0) {
                try (PreparedStatement idPs = con.prepareStatement("SELECT MAX(patient_id) FROM patients");
                     ResultSet idRs = idPs.executeQuery()) {
                    if (idRs.next()) {
                        generatedId = idRs.getInt(1);
                    }
                }
            }

            if (generatedId > 0) {
                System.out.println("Patient Added Successfully. Patient ID: " + generatedId);
            } else {
                System.out.println("Patient Added Successfully.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewPatient(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM patients WHERE patient_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Disease: " + rs.getString("disease"));
            } else {
                System.out.println("Patient Not Found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updatePatient(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("New Disease: ");
            String disease = sc.nextLine();

            PreparedStatement ps =
                    con.prepareStatement("UPDATE patients SET disease=? WHERE patient_id=?");
            ps.setString(1, disease);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated Successfully." : "Patient Not Found.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletePatient(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Patient ID: ");
            int id = sc.nextInt();

            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM patients WHERE patient_id=?");
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Deleted Successfully." : "Patient Not Found.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}