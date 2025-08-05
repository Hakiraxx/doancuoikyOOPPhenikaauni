# Hotel Management System - Hệ Thống Quản Lý Khách Sạn

## Mô tả
Đây là một ứng dụng quản lý khách sạn được viết bằng Java với giao diện đồ họa Swing. Hệ thống cho phép quản lý thông tin khách hàng, phòng, và nhân viên khách sạn.

## Cấu trúc dự án

### Các file chính:
- **Main.java**: File chính chứa giao diện người dùng và logic xử lý
- **Person.java**: Lớp trừu tượng cơ sở cho Customer và Staff
- **Customer.java**: Lớp quản lý thông tin khách hàng
- **Staff.java**: Lớp quản lý thông tin nhân viên
- **Room.java**: Lớp quản lý thông tin phòng
- **Billable.java**: Interface để tính toán hóa đơn

## Yêu cầu hệ thống
- Java 8 trở lên
- IDE hỗ trợ Java (NetBeans)

## Cách cài đặt và chạy

### 1. Biên dịch và chạy
```bash
javac *.java
java Main
```

### 2. Đăng nhập hệ thống
Khi khởi động ứng dụng, bạn sẽ thấy màn hình đăng nhập:

#### Tài khoản quản lý khách hàng:
- **Username**: admin
- **Password**: 12345

#### Tài khoản quản lý nhân viên:
- **Username**: admin2  
- **Password**: 12345

## Hướng dẫn sử dụng

### Giao diện quản lý khách hàng (admin)

Sau khi đăng nhập với tài khoản `admin`, bạn sẽ thấy giao diện chính với các chức năng:

#### 1. **ADD CUSTOMERS** - Thêm khách hàng
- Nhập tên khách hàng
- Nhập số ID
- Nhập số điện thoại
- Nhập ngày nhận phòng (định dạng: dd/MM/yyyy)
- Nhập ngày trả phòng (định dạng: dd/MM/yyyy)
- Chọn loại khách hàng:
  - **DELUX**: Giảm giá 20%
  - **DIAMOND**: Giảm giá 15%
  - **VIP**: Giảm giá 10%
  - **STAFF**: Giảm giá 5%
  - **CUSTOMER**: Không giảm giá
- Nhập số phòng
- Chọn loại phòng:
  - **SUITE**: 200 VND/ngày
  - **DELUXE**: 150 VND/ngày
  - **SUPERIOR**: 100 VND/ngày
  - **STANDARD**: 80 VND/ngày

#### 2. **SEARCH CUSTOMERS BY ID** - Tìm kiếm khách hàng theo ID
- Nhập ID khách hàng cần tìm
- Hệ thống sẽ hiển thị thông tin chi tiết

#### 3. **CHECK AVAILABLE ROOM** - Kiểm tra phòng trống
- Hiển thị danh sách các phòng đã được thuê
- Thông tin bao gồm: số phòng, loại phòng, giá

#### 4. **SHOW ALL CUSTOMERS** - Hiển thị tất cả khách hàng
- Xem danh sách tất cả khách hàng
- Điều hướng từng khách hàng một
- Thông tin hiển thị: tên, ID, SĐT, ngày nhận/trả phòng, loại phòng, giá, giảm giá, tổng tiền

#### 5. **CUSTOMER Classification** - Phân loại khách hàng
- Phân loại theo loại khách hàng (DELUX, DIAMOND, VIP, etc.)
- Phân loại theo loại phòng (SUITE, DELUXE, etc.)

#### 6. **DELETE CUSTOMER** - Xóa khách hàng
- Nhập ID khách hàng cần xóa
- Hệ thống sẽ xóa khách hàng khỏi danh sách

#### 7. **UPDATE CUSTOMER INFORMATION** - Cập nhật thông tin khách hàng
- Nhập ID khách hàng cần cập nhật
- Cập nhật tên, số điện thoại, loại khách hàng

#### 8. **CALCULATE MONTHLYSTATS** - Thống kê theo tháng
- Nhập tháng/năm (định dạng: MM/yyyy)
- Hiển thị tổng số ngày lưu trú và doanh thu trong tháng

#### 9. **SAVE DATA** - Lưu dữ liệu
- Lưu tất cả dữ liệu vào file `data.dat`

### Giao diện quản lý nhân viên (admin2)
- Đăng nhập với tài khoản `admin2`
- Hiện tại chức năng này đang được phát triển

## Cấu trúc dữ liệu

### Loại khách hàng và mức giảm giá:
- **DELUX**: 20% giảm giá
- **DIAMOND**: 15% giảm giá  
- **VIP**: 10% giảm giá
- **STAFF**: 5% giảm giá
- **CUSTOMER**: 0% giảm giá

### Loại phòng và giá:
- **SUITE**: 200 VND/ngày
- **DELUXE**: 150 VND/ngày
- **SUPERIOR**: 100 VND/ngày
- **STANDARD**: 80 VND/ngày

## Lưu trữ dữ liệu
- Dữ liệu khách hàng được lưu trong file `data.dat`
- Dữ liệu nhân viên được lưu trong file `staff.dat`
- Hệ thống tự động tạo file nếu chưa tồn tại
- Dữ liệu được lưu và tải tự động khi khởi động ứng dụng

## Tính năng đặc biệt

### Tính toán hóa đơn tự động:
```
Tổng tiền = Số ngày lưu trú × Giá phòng × (1 - Tỷ lệ giảm giá)
```

### Validation dữ liệu:
- Kiểm tra định dạng ngày tháng
- Kiểm tra ngày trả phòng phải sau ngày nhận phòng
- Tự động chuyển đổi loại khách hàng và phòng về chữ hoa

## Lưu ý
- Hệ thống sử dụng serialization để lưu trữ dữ liệu
- Giao diện được thiết kế với Swing
- Tất cả thông báo và giao diện đều bằng tiếng Việt
- Định dạng ngày: dd/MM/yyyy
- Định dạng tháng thống kê: MM/yyyy

## Tác giả
Nguyễn Tấn Dũng - 24100552
"# doancuoikyOOPPhenikaauni" 
