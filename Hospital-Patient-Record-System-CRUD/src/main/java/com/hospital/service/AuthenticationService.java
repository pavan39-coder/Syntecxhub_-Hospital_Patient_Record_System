package com.hospital.service;

import java.util.Scanner;

public class AuthenticationService {
    public static boolean login(Scanner sc) {
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();

        return (u.equals("admin") && p.equals("admin123"))
                || (u.equals("pavan") && p.equals("1234"));
    }
}