/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.landonhaney.emp_ui;

/**
 *
 * @author landonhaney
 */
public class Crud {
    
    private Database db = new Database();
    
    void register(Employee emp){
        db.register(emp);
    }
    
    void search(int id){
        db.search(id);
    }
    
    void total(){
        db.total();
    }
    void emplist(){
        db.emplist();
    }
   
    
}
