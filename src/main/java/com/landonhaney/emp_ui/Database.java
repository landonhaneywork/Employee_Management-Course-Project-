/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.landonhaney.emp_ui;

/**
 *
 * @author landonhaney
 */
public class Database {
    
    private Employee EDB[] = new Employee[10];
    private int index = 0;
    
    void register(Employee emp){
        EDB[index] = emp;
        System.out.println(emp.getName()+ " is successfully registered.\n");
        index++;
    }
    
    void search(int id){
        for(int i = 0; i < 10; i++){
            if(EDB[i].getId() == id){
                System.out.println("Name: "+EDB[i].getName());
                System.out.println("");
                return;
            }
        }
    }//search
    
    void total(){
        System.out.println(index);
        System.out.println("");
    }
    
    void emplist(){
        for(int i = 0; i < index; i++){
            System.out.println("Employee " +(i+1)+"\n"+ "-------------");
            System.out.println("Name: "+EDB[i].getName() +"\n"+"ID"+ EDB[i].getId() +"\n"+"DOB"+ EDB[i].getDob());
            System.out.println("");
        }
    }
    
}
