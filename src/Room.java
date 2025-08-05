
import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TanDungNguyen
 */
public class Room implements Comparable<Room>,Serializable {
    private String roomNumber;
    private String type;
    private double price;
    private boolean isAvailable;
    public Room(String roomNumber, String type, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isAvailable = isAvailable;
    }
    //get and set
    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type.toUpperCase();
        this.price = switch (this.type) {
            case "SUITE" -> 200.0;
            case "DELUXE" -> 150.0;
            case "SUPERIOR" -> 100.0;
            case "STANDARD" -> 80.0;
            default -> {
                this.type = "STANDARD";
                yield 80.0;
            }
        };
    }

    public double getPrice() {
        return switch (this.type) {
            case "SUITE" -> 200.0;
            case "DELUXE" -> 150.0;
            case "SUPERIOR" -> 100.0;
            case "STANDARD" -> 80.0;
            default -> {
                this.type = "STANDARD";
                yield 80.0;
            }
        };
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    
    @Override
    public String toString() {
        return "Room[" + "roomNumber=" + roomNumber + ", type=" + type + ", price=" + price + ", isAvailable=" + isAvailable + ']';
    }
    
    //sap xep :b
    @Override
    public int compareTo(Room o) {
        return this.roomNumber.compareTo(o.roomNumber);
    }
    
}
