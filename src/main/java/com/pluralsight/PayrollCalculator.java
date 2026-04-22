package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //prompt the user to enter their first and last name
        System.out.print("Enter your first and last name: ");
        String name = scanner.nextLine();

        //prompt the user to enter their hours worked in a float
        System.out.print("Enter your hours worked: ");
        float hoursWorked = scanner.nextFloat();

        //prompt the user to enter their hourly pay rate in a float
        System.out.print("Enter your pay rate: ");
        float PayRate = scanner.nextFloat();

        //calculate the gross pay by multiplying hours worked by hourly pay rate
        float grossPay = hoursWorked * PayRate;

        //display the employee's name and gross pay
        System.out.print(name + "'s gross pay is: $" + grossPay);

        // calculate overtime pay for 40+ hours making 1.5 times the regular pay rates
        if (hoursWorked > 40) {
            float overTimeHours = hoursWorked - 40;
            float overTimePay = overTimeHours * PayRate * 1.5f;
            grossPay += overTimePay;
            System.out.print(" with overtime pay of $" + overTimePay);
        }
    }
}
