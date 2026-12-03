/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package customer;

import java.util.Scanner;

public class getCustomerInformation {
    private String customerId;
    
    public String getCustomerId() {
      return customerId;
    }
    
    public int getCustomerInformation(){
      Scanner input = new Scanner (System.in);
      
      String[] customerName = new String[50];
      String[] customerId = new String[10];
      String[] phoneNumber = new String[15];
      int block = 0;
      int age = 0;
      
      System.out.println("Please enter your name : ");
      customerName[0] = input.nextLine();
      
      System.out.print("Please enter your ID (S (20-59) /W (60-100) /A (1-19) ) : ");
      customerId[0] = input.nextLine();
      this.customerId = customerId[0];
      
      if (!customerId[0].isEmpty()){
        char firstLetter = customerId[0].charAt(0);
    
          switch (firstLetter) {
              case 'S':
              case 's':
                  age = 20 + (int)(Math.random() * 40);
                  break;
              case 'W':
              case 'w':
                  age = 60 + (int)(Math.random() * 41);
                  break;
              case 'A':
              case 'a':
                  age = 1 + (int)(Math.random() *19);
                  System.out.println("You still a child.");
                  System.exit (0);
              default:
                  System.out.println("You not belong here.");
                  System.exit (0);
          }
      }
      
      System.out.print("Please enter your phone number : ");
      phoneNumber[0] = input.nextLine();
      
      System.out.print("Please enter your block (0-5) : ");
      block = input.nextInt();
      
      while (block < 0 || block > 5){
          System.out.println("\nInvalid block number. Please try again!");
          System.out.print("Please enter your block (0-5): ");
          block = input.nextInt();
      }

      String address = null;

      switch (block) {
            case 0 -> address = "Block 0-01, Jalan Tun Aminah 1/2, Taman Tun Aminah 2, 87005, Zimbabwe";
            case 1 -> address = "Block 0-02, Jalan Tun Aminah 1/2, Taman Tun Aminah 2, 87005, Zimbabwe";
            case 2 -> address = "Block 0-03, Jalan Tun Aminah 1/2, Taman Tun Aminah 2, 87005, Zimbabwe";
            case 3 -> address = "Block 0-04, Jalan Tun Aminah 1/2, Taman Tun Aminah 2, 87005, Zimbabwe";
            case 4 -> address = "Block 0-05, Jalan Tun Aminah 1/2, Taman Tun Aminah 2, 87005, Zimbabwe";
            case 5 -> address = "Block 0-06, Jalan Tun Aminah 1/2, Taman Tun Aminah 2, 87005, Zimbabwe";
      }
      
      System.out.println("\n****************Customer Information****************");
      System.out.println("Name : "+customerName[0]);
      System.out.println("Age : "+age);
      System.out.println("ID : "+customerId[0]);
      System.out.println("Number phone : "+phoneNumber[0]);
      System.out.println("Block Number : "+block);
      System.out.println("Address : "+address);
      System.out.println("*********************************************************");
      System.out.println("Customer information saved successfully.");
      
      return age;
    }
}

      