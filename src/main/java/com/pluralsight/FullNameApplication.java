package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Please enter your name");
        System.out.print("First name: ");
        String firstName = input.nextLine();

        System.out.print("Last name: ");
        String lastName = input.nextLine();

        System.out.print("Middle name: ");
        String middleName = input.nextLine();

        System.out.print("Suffix name: ");
        String userSuffix = input.nextLine();


        if (firstName.isEmpty()) {
            System.out.print("First name: ");
            firstName = input.nextLine();
        } else {
            firstName = firstName.substring(0,1).toUpperCase() + firstName.substring(1).toLowerCase();
        }

        if (lastName.isEmpty()) {
            System.out.print("Last name: ");
            lastName = input.nextLine();
        } else {
            lastName = lastName.substring(0,1).toUpperCase() + lastName.substring(1).toLowerCase();
        }

        if (middleName.isEmpty()) {
            middleName = "";
        } else {
            String newMiddleName = middleName.charAt(0) + "";
            middleName =  " " + newMiddleName.toUpperCase() + ". ";
        }

        if (userSuffix.isEmpty()) {
            userSuffix = "";
        } else {
            userSuffix = ", " + userSuffix.substring(0,1).toUpperCase() + userSuffix.substring(1).toLowerCase();
        }

        System.out.print(firstName + middleName + lastName + userSuffix);
    }
}
