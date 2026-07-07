package practice;

public class Main {
    public static void main(String[] args) {
        Book[] books = new Book[3];

        for (int i = 0; i < books.length; i++) {
            books[i] = new Book();

            books[i].bookId = "B00" + (i + 1);
            books[i].bookName = "Sách lập trình Java vol " + (i + 1);
            books[i].price = 5000 * (i + 1);
        }

        System.out.println("DANH SÁCH SÁCH TRONG MẢNG");
        for (int i = 0; i < books.length; i++) {
            System.out.printf("\n*********** Quyển sách thứ %d ************\n", i + 1);
            books[i].displayInfo();
        }
    }
}
