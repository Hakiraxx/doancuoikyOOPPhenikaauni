
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TanDungNguyen
 */
public class Main {
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Staff> staffList = new ArrayList<>();
    private static final String FILE_NAME = "data.dat";
    private static final String STAFF_NAME = "staff.dat";
    private static JFrame frame, staffFrame;
    private static JTextArea displayArea;
    
    public static void main(String[] args) throws FileNotFoundException {
        String userType = login();
        while (userType == null) {
            userType = login();
        }
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
                out.writeObject(new ArrayList<Customer>());  // Ghi danh sach rong
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Khong Tao Duoc File Du Lieu", "ERR", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        }
        loadData();
        if (userType.equals("admin")) {
            createAndShowGui();
        } else if (userType.equals("admin2")) {
            createAndShowStaffGui();
        }
    }
    
    //Login, admin 1 Qly Khach Hang, admin2 Qly Nhan Vien 
    private static String login(){
        JPanel panel = new JPanel(new GridLayout(2, 2));
        JLabel userLabel = new JLabel("User Name: ");
        JLabel passsLabel = new JLabel("PassWord: ");
        JTextField userField = new JTextField(10);
        JPasswordField passField = new JPasswordField(10);
        panel.add(userLabel); panel.add(userField);
        panel.add(passsLabel); panel.add(passField);
        int result = JOptionPane.showConfirmDialog(null, panel, "Login", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.CANCEL_OPTION || result == JOptionPane.CLOSED_OPTION) {
            JOptionPane.showMessageDialog(null, "Dong Ung Dung", "Cancel Login", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
            return null;
        }
        if(result == JOptionPane.OK_OPTION){
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if (user == null || user.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Sai UserName hoac PassWord Vui Long Nhap Lai", "Login Failed", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            if (user.equals("admin") && pass.equals("12345")) {
                return "admin";
            } else if (user.equals("admin2") && pass.equals("12345")) {
                return "admin2";
            } else {
                JOptionPane.showMessageDialog(null, "Sai UserName hoac PassWord Vui Long Nhap Lai", "Login Failed", JOptionPane.ERROR_MESSAGE);
                return null;
            }
        }
        return null;
    }
    //Giao diện quản lý nhân viên
    private static void createAndShowStaffGui(){
        staffFrame = new JFrame("He Thong Quan Ly Nhan Vien");
        staffFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        staffFrame.setSize(600, 400);
        staffFrame.setLayout(new BorderLayout());
        JTextArea staffArea = new JTextArea();
        staffArea.setEditable(false);
        staffArea.setText("Chao mung den trang quan ly nhan vien!\nChuc nang nay dang duoc phat trien.");
        staffFrame.add(new JScrollPane(staffArea), BorderLayout.CENTER);
        staffFrame.setVisible(true);
    }
    
    //Khoi Tao Giao Dien Nguoi Dung
    private static void createAndShowGui(){
        frame = new JFrame("He Thong Quan Ly Khach San");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        frame.add(new JScrollPane(displayArea), BorderLayout.CENTER);
        //JPanel buttonPanel = new JPanel(new GridLayout(4,2));
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        addButton(buttonPanel, "ADD CUSTOMERS", e -> addCustomers());
        addButton(buttonPanel, "SEARCH CUSTOMERS BY ID", e -> searchCustomByID());
        addButton(buttonPanel, "CHECK AVAILABLE ROOM", e -> checkIsAvailableRoom());
        addButton(buttonPanel, "SHOW ALL CUSTOMERS", e -> displayCustomers());
        addButton(buttonPanel, "CUSTOMER CLASSIFICATION", e -> CustomerClassification());
        addButton(buttonPanel, "DELETE CUSTOMER", e -> DeleteCustomer());
        addButton(buttonPanel, "UPDATE CUSTOMER INFORMATION", e -> updateCustomerByID());
        addButton(buttonPanel, "CALCULATE MONTHLYSTATS", e -> calculateMonthlyStats());
        addButton(buttonPanel, "SAVE DATA", e -> saveData());
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
    
    //them button
    private static void addButton(JPanel panel, String label, ActionListener action){
        JButton button = new JButton(label);
        button.addActionListener(action);
        panel.add(button);
    }
    
    //Them Customer
    private static void addCustomers(){
        try{
            String name = JOptionPane.showInputDialog("Ten Khach Hang: ");
            String id = JOptionPane.showInputDialog("Nhap so ID: ");
            String phone = JOptionPane.showInputDialog("Nhap So Dien Thoai: ");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate in = null;
            LocalDate out = null;
            while (true) {
                try {
                     String inStr = JOptionPane.showInputDialog("Nhap Ngay Nhan Phong (dd/MM/yyyy): ");
                     in = LocalDate.parse(inStr, formatter);
                      if (in.getDayOfMonth() < 1 || in.getDayOfMonth() > 31 || in.getMonthValue() < 1 || in.getMonthValue() > 12) {
                           throw new Exception("Ngay hoac thang khong hop le!");
                        }
                     String outStr = JOptionPane.showInputDialog("Nhap Ngay Tra Phong (dd/MM/yyyy): ");
                     out = LocalDate.parse(outStr, formatter);
                     if (out.getDayOfMonth() < 1 || out.getDayOfMonth() > 31 || out.getMonthValue() < 1 || out.getMonthValue() > 12) {
                     throw new Exception("Ngay hoac thang khong hop le!");
                }
        if (out.isBefore(in)) {
            display("Ngay tra phong phai sau ngay nhan phong!");
            continue;
        }
        break; // exit loop if all are correct : )
    } catch (Exception e) {
        display("Ngay hoac dinh dang khong hop le. Vui long nhap lai (dd/MM/yyyy)!");
    }
}
            String UserType = JOptionPane.showInputDialog("Nhap Loai Khach Hang (DELUX, DIAMOND, VIP, STAFF, CUSTOMER): ").toUpperCase();
            if (UserType == null || UserType.trim().isEmpty()) {
            UserType = "CUSTOMER";
            }
            String roomNo = JOptionPane.showInputDialog("Nhap So Phong: ");
            String type = JOptionPane.showInputDialog("Nhap Loai Phong (SUITE, DELUXE, SUPERIOR, STANDARD): ").toUpperCase();
            if (type == null || type.trim().isEmpty()) {
            type = "STANDARD";
            } 
            Room room = new Room(roomNo, type, false);
            rooms.add(room);
            customers.add(new Customer(name, id, phone, in, out, UserType, room));
            display("Da Them Khach Hang " + name);
        } catch(Exception e){
            display("Du Lieu Khong Hop Le");
        }
    }
    
    //hien thi danh sach nguoi o khach san
    private static void displayCustomers(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        if(customers.isEmpty()){
            display("Hien Tai Khong Co Khach Hang Nao");
            return;
        }
        for (int i = 0; i < customers.size(); i++) {
        StringBuilder result = new StringBuilder();
        Customer c = customers.get(i);
        result.append("STT ").append(i + 1).append(" / ").append(customers.size()).append("\n\n");
        result.append("Customer Name: ").append(c.getName()).append("\n");
        result.append("ID: ").append(c.getIDnumber()).append("\n");
        result.append("PhoneNumber: ").append(c.getPhone()).append("\n");
        result.append("DateIN: ").append(c.getCheckIn().format(formatter)).append("\n");
        result.append("DateOut: ").append(c.getCheckOut().format(formatter)).append("\n");
        result.append("Room Type: ").append(c.getRoom().getType()).append("\n");
        result.append("Room Number: ").append(c.getRoom().getRoomNumber()).append("\n");
        result.append("Prince: ").append(c.getRoom().getPrice()).append(" VND\n");
        result.append("Room Available: ").append(c.getRoom().isIsAvailable()).append("\n");
        result.append("Customer Type: ").append(c.getType()).append("\n");
        result.append("Discount: ").append(c.getDiscount() * 100).append("%\n");
        result.append("Total: ").append(c.calculateBill()).append(" VND");
        int option = JOptionPane.showOptionDialog(
                null,
                result.toString(),
                "STT " + (i + 1),
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                new String[]{"NEXT", "EXIT"},
                "NEXT"
        );

        if (option != JOptionPane.YES_OPTION) {
            break;
        }
    }

       // display(result.toString());
    };
    
    //tim kiem theo ID
    private static void searchCustomByID(){
        if(customers.isEmpty()){
            display("Danh Sach Rong");
        } 
            String id = JOptionPane.showInputDialog("Nhap ID khach hang can tim");
            if(id == null || id.trim().isEmpty()){
                display("ID khong hop le");
                return;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    for (Customer c : customers) {
        if (c.getIDnumber().equalsIgnoreCase(id.trim())) {
            StringBuilder result = new StringBuilder();
            result.append("Customer Name: ").append(c.getName()).append("\n");
            result.append("ID: ").append(c.getIDnumber()).append("\n");
            result.append("PhoneNumber: ").append(c.getPhone()).append("\n");
            result.append("Date IN: ").append(c.getCheckIn().format(formatter)).append("\n");
            result.append("Date OUT: ").append(c.getCheckOut().format(formatter)).append("\n");
            result.append("Room Type: ").append(c.getRoom().getType()).append("\n");
            result.append("RoomNO: ").append(c.getRoom().getRoomNumber()).append("\n");
            result.append("Room Available: ").append(c.getRoom().isIsAvailable()).append("\n");
            result.append("Prince: ").append(c.getRoom().getPrice()).append("\n");
            result.append("Customer Type: ").append(c.getType()).append("\n");
            result.append("Discount: ").append(c.getDiscount() * 100).append("%").append("\n");
            result.append("Total: ").append(c.calculateBill()).append("\n");
            display(result.toString());
            return;
        }
    }
        display("Không tìm thấy khách hàng với ID: " + id);
        }
    
    //kiem tra cac phong da duoc thue
    private static void checkIsAvailableRoom(){
        StringBuilder result = new StringBuilder();
        result.append("Cac Phong Da Duoc Thue:\n");
        result.append("=========================\n");
        boolean found = false;
        for(Customer c: customers){
             if (!c.getRoom().isIsAvailable()) {
            result.append("ROOM NUMBER: ").append(c.getRoom().getRoomNumber()).append("\n");
            result.append("ROOM TYPE: ").append(c.getRoom().getType()).append("\n");
            result.append("PRICE: ").append(c.getRoom().getPrice()).append("\n\n");
            result.append("=========================\n");
            found = true;
          }
        }
        if(found){ display(result.toString()); }
        else{ display("Tat Ca Cac Phong Hien Dang Trong (Available)."); }
    }
    
    //phan loai
    private static void CustomerClassification(){
        if(customers.isEmpty()) {
            display("Danh Sach Trong");
            return;
        }
        StringBuilder result = new StringBuilder();
        result.append("PHAN LOAI THEO KHACH HANG\n");
        for(Customer c: customers){
            result.append("CUSTOMER TYPE: ").append(c.getType()).append("\n");
            if(c instanceof Customer){
                result.append("NAME: ").append(c.getName())
                .append("ROOMID: ").append(c.getRoom().getRoomNumber())
                .append("ROOM TYPE").append(c.getRoom().getType()).append("\n");
            }
        }
        result.append("\nPHAN LOAI THEO LOAI PHONG \n");
        for (Customer c : customers) {
        result.append("Room Type: ").append(c.getRoom().getType()).append("\n");
        result.append("NAME: ").append(c.getName()).append("\n")
              .append("ID: ").append(c.getIDnumber()).append("\n")
              .append("CustomerType: ").append(c.getType()).append("\n");
    }
        display(result.toString());
    
        
    }
    
    //xoa khach hang theo ID
    private static void DeleteCustomer(){
        boolean remove = false;
        String id = JOptionPane.showInputDialog("Nhap ID Khach Hang");
        for(int i = 0; i < customers.size(); i++){
            if(customers.get(i).getIDnumber().equals(id)){
                customers.remove(i);
                display("Da Xoa ID: "+ id);
                remove = true;
                break;
            
            }
        }
        if(!remove){
            display("Khong Tim Thay Khach Hang Mang ID: " + id);
        }
    }
    //Sua Thong Tin Khach Hang Theo ID
    private static void updateCustomerByID() {
    String id = JOptionPane.showInputDialog("Nhập ID khách hàng cần cập nhật:");
    boolean found = false;

    for (int i = 0; i < customers.size(); i++) {
        Customer c = customers.get(i);
        if (c.getIDnumber().equals(id)) {
            String newName = JOptionPane.showInputDialog("Tên mới:", c.getName());
            String newPhone = JOptionPane.showInputDialog("SĐT mới:", c.getPhone());
            String type = JOptionPane.showInputDialog("Loại khách hàng mới (DELUX, DIAMOND, VIP, STAFF, CUSTOMER):", c.getType()).toUpperCase();
            c.setName(newName);
            c.setPhone(newPhone);
            c.setType(type);

            display("Đã cập nhật thông tin cho ID: " + id);
            found = true;
            break;
        }
    }

    if (!found) {
        display("Không tìm thấy khách hàng có ID: " + id);
    }
}
    //Thong Ke 
    private static void calculateMonthlyStats() {
    try {
        String input = JOptionPane.showInputDialog("Nhập tháng và năm (định dạng MM/yyyy):");
        if (input == null || input.trim().isEmpty()) return;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
        LocalDate targetMonth = LocalDate.parse("01/" + input, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        int year = targetMonth.getYear();
        int month = targetMonth.getMonthValue();
        long totalDays = 0;
        double totalRevenue = 0;
        for (Customer c : customers) {
            LocalDate checkIn = c.getCheckIn();
            LocalDate checkOut = c.getCheckOut();
            LocalDate start = checkIn.isBefore(targetMonth.withDayOfMonth(1)) ? targetMonth.withDayOfMonth(1) : checkIn;
            LocalDate end = checkOut.isAfter(targetMonth.withDayOfMonth(targetMonth.lengthOfMonth())) ? 
                            targetMonth.withDayOfMonth(targetMonth.lengthOfMonth()) : checkOut;
            if (!start.isAfter(end)) {
                long daysInMonth = java.time.temporal.ChronoUnit.DAYS.between(start, end);
                totalDays += daysInMonth;
                totalRevenue += daysInMonth * c.getRoom().getPrice() * (1 - c.getDiscount());
            }
        }
        if (totalDays == 0) {
            display("KHONG TIM THAY DU LIEU " + input);
            return;
        }
        StringBuilder result = new StringBuilder();
        result.append("THONG KE THANG").append(input).append("\n");
        result.append("=============================\n");
        result.append("TONG SO NGAY LUU TRU: ").append(totalDays).append(" ngày\n");
        result.append("DOANH THU: ").append(String.format("%.0f", totalRevenue)).append(" VND\n");
        display(result.toString());
    } catch (Exception e) {
        display("Lỗi: Định dạng không hợp lệ. Vui lòng nhập đúng dạng MM/yyyy");
    }
}

    //save data ghi tu nay gio
    private static void saveData(){
        try(FileOutputStream fop = new FileOutputStream(FILE_NAME);
            ObjectOutputStream oos = new ObjectOutputStream(fop)
                ){
            oos.writeObject(customers);
            display("Da Ghi Du Lieu Thanh Cong");
        } 
        catch (IOException e) {
            System.err.println(e.getMessage());
        }
    
    }
     
    private static void loadData() throws FileNotFoundException{
        // Load Customer
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){
            customers = (ArrayList<Customer>) ois.readObject();
            System.out.println("LOAD DATA CUSTOMER DONE");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        // Load Staff
        File staffFile = new File(STAFF_NAME);
        if (staffFile.exists()) {
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(STAFF_NAME))){
                staffList = (ArrayList<Staff>) ois.readObject();
                System.out.println("LOAD DATA STAFF DONE");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            staffList = new ArrayList<>();
            System.out.println("CREATE FILE DONE");
        }
    }
    private static void display(String message) {
        JOptionPane.showMessageDialog(null, message);
    }
}
