/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentgradecalculator;

/**
 *
 * @author lonel
 */
import java.util.Scanner;
public class StudentGradeCalculator {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
        System.out.println("What is Your Name? ");
        String name = input.nextLine();
        System.out.println("Welcome " + name);
        
        System.out.println("Enter your Mathematics Marks");
        double maths = input.nextDouble();
        System.out.println("Enter your computer science Marks");
        double computer = input.nextDouble();
        System.out.println("Enter Your Statistics Marks");
        double stats = input.nextDouble();
        System.out.println("Enter Yout Physics Marks");
        double physics = input.nextDouble();
       double average = (maths + computer + stats + physics) / 4;
        System.out.println("Your Average is " + average );
      if (average >= 75)
            System.out.println("Congratulations you passed with Distinction");
      else if (average >= 50)
            System.out.println(" Congratulations You Passed");
      else 
            System.out.println("Unfortunately You have not met the minimum requirements for a pass");
    }
}
