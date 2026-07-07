package practice;

public class Book {
    String bookId;
    String bookName;
    double price;

    void displayInfo() {
        System.out.println("Mã sách: " + bookId);
        System.out.println("Tên sách: " + bookName);
        System.out.println("Giá: " + price);
    }
}
