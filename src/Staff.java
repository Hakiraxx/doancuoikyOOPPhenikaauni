
import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TanDungNguyen
 */
public class Staff extends Person implements Serializable {
    private String position;
    private double salary;
    public Staff(String name, String IDnumber, String phone, String position, double salary) {
        super(name, IDnumber, phone);
        this.position = position;
        this.salary = salary;
    }
    
    //get and set
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    //set role staff cho nhan vien :b
    @Override
    public String getRole() {
        return "Staff";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Position: " + position + ", Salary: " + salary;
    }
    
}
