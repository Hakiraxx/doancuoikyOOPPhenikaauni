
import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TanDungNguyen
 */
public abstract class Person implements Serializable  {
    private String name, IDnumber, phone;
    public Person(String name, String IDnumber, String phone){
        this.name = name;
        this.IDnumber = IDnumber;
        this.phone = phone;
    }
    //get and set
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getIDnumber() {
        return IDnumber;
    }
    public void setIDnumber(String IDnumber) {
        this.IDnumber = IDnumber;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    //xem doi tuong thuoc role nao
    public abstract String getRole();
    
    @Override
    public String toString() {
        return "Person[" + "name=" + name + ", IDnumber=" + IDnumber + ", phone=" + phone + ']  ';
    }
}
