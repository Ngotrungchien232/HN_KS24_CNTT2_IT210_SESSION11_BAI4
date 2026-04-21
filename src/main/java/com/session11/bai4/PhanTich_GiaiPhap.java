package com.session11.bai4;

import org.apache.catalina.startup.Tomcat;

import javax.swing.*;
import java.util.Properties;

public class PhanTich_GiaiPhap {
}

//Phần 1 - Phân tích: Quản lý cấu hình mặc định
//1. Spring Boot quản lý các cấu hình mặc định như thế nào?
//
//Spring Boot áp dụng triết lý "Convention over Configuration" (Quy ước hơn Cấu hình).
//
//Nó tích hợp sẵn một tập hợp các giá trị mặc định ngầm định (ví dụ: mặc định dùng Tomcat, mặc định chạy port 8080).
// không cần khai báo nếu muốn dùng mặc định, nhưng hoàn toàn có thể ghi đè (override) các giá trị này thông qua file application.properties
//        (hoặc application.yml).
//
//        2. Tìm danh sách các cấu hình này ở đâu?
//
// có thể tra cứu toàn bộ danh sách hàng trăm thuộc tính mặc định tại trang tài liệu chính thức của Spring Boot ở phần: Common Application Properties .
