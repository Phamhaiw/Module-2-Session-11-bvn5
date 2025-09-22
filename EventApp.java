package bvn2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class EventApp {
    static List<Event> eventList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void addEvent(){
        System.out.println("\n--- Thêm sự kiện mới ---");
        System.out.print("Nhập tên sự kiện: ");
        String name = scanner.nextLine();
        LocalDateTime startDate = null;
        LocalDateTime endDate = null;
        boolean isValid = false;
        do{
            try{
                System.out.print("Nhập thời gian bắt đầu (yyyy-MM-dd HH:mm): ");
                String startInput = scanner.nextLine();
                startDate = LocalDateTime.parse(startInput, formatter);
                System.out.print("Nhập thời gian kết thúc (yyyy-MM-dd HH:mm): ");
                String endInput = scanner.nextLine();
                endDate = LocalDateTime.parse(endInput, formatter);
            } catch(DateTimeParseException e){
                System.out.println("Định dạng thời gian không hợp lệ");
            }
            if (endDate.isBefore(startDate)) {
                System.out.println("Lỗi: Thời gian kết thúc phải sau thời gian bắt đầu. Vui lòng nhập lại.");
            } else {
                isValid = true;
            }
            Event newEvent = new Event(name, startDate, endDate);
            eventList.add(newEvent);
            System.out.println("Sự kiện '" + name + "' đã được thêm thành công.");
        } while(!isValid);
    }
    public static void displayEvent(){
        System.out.println("\n--- Danh sách các sự kiện ---");
        if(eventList.isEmpty()){
            System.out.println("Hiện không có sự kiện nào.");
        } else {
            eventList.forEach(System.out::println);
        }
    }
}