/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.landonhaney.emp_ui;

/**
 *
 * @author landonhaney
 */
public class Employee {
    
    private String name;
    private int id;
    private String dob;
    
    public String getName(){
        return name;
    }

    public int getId() {
        return id;
    }

    public String getDob() {
        return dob;
    }
    
    
/*
    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }
    */

    public Employee(String name, int id, String dob) {
        this.name = name;
        this.id = id;
        this.dob = dob;
    }
}
