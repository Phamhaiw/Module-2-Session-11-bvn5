package bvn2;


import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EventApp eventApp = new EventApp();
        do{
            System.out.println("\n--- MENU QUẢN LÝ SỰ KIỆN ---");
            System.out.println("1. Thêm sự kiện");
            System.out.println("2. Xem danh sách sự kiện");
            System.out.println("3. Thoát");
            System.out.print("Nhập lựa chọn của bạn: ");
            int choice =  scanner.nextInt();
            switch (choice){
                case 1:eventApp.addEvent();
                    break;
                case 2:eventApp.displayEvent();
                    break;
                case 3: System.exit(0);
                    break;
                default:System.out.println("Lựa chọn không hợp lệ.");
            }
        } while(true);
    }
}