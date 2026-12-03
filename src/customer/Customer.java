/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package customer;

import java.util.Scanner;

public class Customer {
    

    public static void main(String[] args) {
       
       System.out.println("****************Getting customer information****************");
       
       getCustomerInformation information = new getCustomerInformation();
       int age = information.getCustomerInformation();
       
       System.out.println("\n****************Getting the customer bill****************");
       
       monthlyBill bill = new monthlyBill();
       bill.monthlyBill(information.getCustomerId());
       
       
       System.out.println("\n****************Apply the discount****************");
       
       applySeniorDiscount discount = new applySeniorDiscount ();
       double finalAmount = discount.applySeniorDiscount(age);
       
       System.out.println("*****************************************************");
       
    }
}