
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TanDungNguyen
 */
import java.io.Serializable;
public class Customer extends Person implements Billable, Serializable{
    private LocalDate CheckIn;
    private LocalDate CheckOut;
    private Room room;
    private String type;

    

    public Customer(String name, String IDnumber, String phone, LocalDate CheckIn, LocalDate CheckOut, String type, Room room) {
        super(name, IDnumber, phone);
        this.CheckIn = CheckIn;
        this.CheckOut = CheckOut;
        this.room = room;
        this.type = type.toUpperCase();
    }
    
    public String getType(){
        return type;
    }
    public void setType(String type) {
        this.type = switch (type.toUpperCase()) {
            case "DELUX" -> "DELUX";
            case "DIAMOND" -> "DIAMOND";
            case "VIP" -> "VIP";
            case "STAFF" -> "STAFF";
            default -> "CUSTOMER";
        };
    }
    public double getDiscount() {
        return switch (type) {
            case "DELUX" -> 0.20;
            case "DIAMOND" -> 0.15;
            case "VIP" -> 0.10;
            case "STAFF" -> 0.05;
            default -> 0.0;
        };
    }

    public LocalDate getCheckIn() {
        return CheckIn;
    }

    public void setCheckIn(LocalDate CheckIn) {
        this.CheckIn = CheckIn;
    }

    public LocalDate getCheckOut() {
        return CheckOut;
    }

    public void setCheckOut(LocalDate CheckOut) {
        this.CheckOut = CheckOut;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
    
     //xep role
    @Override
    public String getRole() {
        return "Customer";
    }
    
    //tinh tien phong
    @Override
    public double calculateBill() {
        long days = java.time.temporal.ChronoUnit.DAYS.between(CheckIn, CheckOut);
        double BaseAmount = days * room.getPrice();
        return BaseAmount * (1 - getDiscount());
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Check-in: " + CheckIn + ", Check-out: " + CheckOut + ", Room: [" + room.toString() + "]";
    }
    
}
