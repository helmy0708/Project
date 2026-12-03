/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package customer;

import java.util.Scanner;

public class applySeniorDiscount {
    public double applySeniorDiscount (int age){
        
        Scanner input = new Scanner (System.in);
        
        double special = 0.00;

        System.out.print("Please enter the amount of your bill (RM) : ");
        double amount = input.nextDouble();
        
        if (age >= 60){
            special = amount * 0.30 ;
        }
        else {
            System.out.println("You don't get any discount.");
        }
        
        double finalAmount = amount - special;
        System.out.printf("Your current bill is %.2f\n",finalAmount);
        return finalAmount;
    }
}
