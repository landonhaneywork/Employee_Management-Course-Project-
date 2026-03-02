/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.landonhaney.emp_ui;

import java.util.Scanner;

/**
 *
 * @author landonhaney
 */
public class Ui {
    
    Crud crud = new Crud();
    Scanner scanint = new Scanner(System.in);
    Scanner scan = new Scanner(System.in);
    
    void showMenu(){
        while(true) {   
            System.out.print("Menu\n---------------\n1. Register\n2. Search by ID\n3. Total number of employees\n4. Employee List\n5. Quit\n\nEnter the number for the action you want completed:");
            int menu = scanint.nextInt();

            if(menu == 1){
                System.out.println("Enter ID: ");
                int id = scanint.nextInt();
                System.out.println("Enter Name: ");
                String name = scan.nextLine();
                System.out.println("Enter DOB: ");
                String dob = scan.nextLine();

                Employee emp = new Employee(name, id, dob);
                /*emp.setName(name);
                emp.setId(id);
                emp.setDob(dob);
                */
                
                crud.register(emp);

            } 
            if(menu == 2){
                System.out.println("Enter ID for the desired employee:");
                int idsearch = scanint.nextInt();
                crud.search(idsearch);

            }
            
            if(menu == 3){
                crud.total();
            }
            
            if(menu == 4){
                crud.emplist();
            }

            if(menu == 5){
                System.out.println("Terminating......");
                System.exit(0);
            }
        }
    
    }
    
    
    
}
