/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package customer;

import java.util.Scanner;
import java.time.LocalDate;

public class monthlyBill {
    public void monthlyBill(String customerId){
    
        Scanner input = new Scanner (System.in);
 
        final int P1 = 5;
        final double P2 = 0.05;
        double waterRate = 0;
        
        System.out.println("Customer ID : "+customerId);
        
        int billId = 1000 + (int)(Math.random() * 100000);
        System.out.println("Bill id : "+billId);
        
        LocalDate currentDate = LocalDate.now();
        System.out.println("Date : "+currentDate);
        
        System.out.println("*************************************************");
        
        System.out.print("\nPlease enter the water usage (minumum 1000) in liters : ");
        double waterUsage = input.nextDouble();
        
        while (waterUsage < 1000){
            if (waterUsage < 0){
                System.out.print("Error : Usage cannot be negative.\n");
            }
            else{
                System.out.print("Error : Water usage must at least 1000 liters.\n");
            }
            System.out.print("\nPlease enter the water usage (minumum 1000) in liters : ");
            waterUsage = input.nextDouble();
        }
        
        waterRate =  0.65;
        
        double waterTotalCost = waterUsage * waterRate;
        
        System.out.print("Please enter  the electricity usage (minimum 0) in kWh : ");
        double electricityUsage = input.nextDouble();
        
        System.out.print("Please enter the internet usage (minimum 0) in GB : ");
        double internetUsage = input.nextDouble();
        
        while (electricityUsage < 0 || internetUsage < 0){
            System.out.println("Error : Usage cannot be negative.");
            
            System.out.print("Please enter  the electricity usage (minimum 0) in kWh : ");
            electricityUsage = input.nextDouble();
        
            System.out.print("Please enter the internet usage (minimum 0) in GB : ");
            internetUsage = input.nextDouble();
        }
        
        
        double electricityRate = P2;
        double electricityTotalCost = 200 + (P1 * 10) + (electricityUsage * electricityRate);
        double internetRate;
        
        if (internetUsage <= 29){
           internetRate = 0.20;
        }
        else if (internetUsage <= 100){
            internetRate = 0.35;
        }
        else if (internetUsage <= 500){
            internetRate = 0.50;
        }
        else{
            internetRate = 1.00;
        }
        
        double internetTotalCost = internetUsage * internetRate;
        double totalBill = waterTotalCost + electricityTotalCost + internetTotalCost;
        
        System.out.print("\n****************Calculate the raw amount****************");
        System.out.printf("\nWater cost : RM %.2f",waterTotalCost);
        System.out.printf("\nElectricity cost : RM %.2f",electricityTotalCost);
        System.out.printf("\nInternet cost : RM %.2f",internetTotalCost);
        System.out.printf("\nTotal bill : RM %.2f\n",totalBill);
        
    }
}
