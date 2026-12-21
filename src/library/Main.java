package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== LIBRARY ===");
        Library lib1 = new Library("AITU Library", "Astana", 950, true);
        Library lib2 = new Library();
        lib1.info();
        lib2.info();
        System.out.println("Is AITU Library large? " + lib1.isLarge());
        lib1.addBooks(100);
        System.out.println("Is AITU Library large now? " + lib1.isLarge());
        lib1.info();

        System.out.println();
        System.out.println("=== BOOKS ===");
        Book b1 = new Book("Abai Zholy", 450, 3500.0, true);
        Book b2 = new Book();
        b1.info();

        System.out.println("Before change:");
        b2.info();
        b2.setTitle("Clean Code");
        b2.setPages(464);
        b2.setPrice(5000.0);
        System.out.println("After change:");
        b2.info();
        b2.setPages(-10);

        System.out.println("Discount price of " + b1.getTitle() + ": " + b1.getDiscountPrice() + " tg");

        System.out.println();
        System.out.println("=== MEMBER FROM INPUT ===");
        System.out.print("Enter member name: ");
        String name = sc.nextLine();
        System.out.print("Enter member age: ");
        int age = sc.nextInt();
        Member m1 = new Member(name, age, 0);
        Member m2 = new Member();
        m1.info();

        System.out.println("Before change:");
        m2.info();
        m2.setName("Diyar");
        m2.setAge(19);
        System.out.println("After change:");
        m2.info();

        System.out.println(m1.getName() + " can borrow: " + m1.canBorrow());
        m1.borrow(b1);
        m1.borrow(b1);
        m1.info();

        System.out.println();
        System.out.println("=== ARRAY OF BOOKS ===");
        Book[] books = new Book[3];
        books[0] = new Book("Harry Potter", 320, 4000.0, true);
        books[1] = new Book("The Little Prince", 96, 2000.0, false);
        books[2] = new Book("1984", 328, 3000.0, true);

        double total = 0;
        for (int i = 0; i < books.length; i++) {
            books[i].info();
            total = total + books[i].getPrice();
        }
        System.out.println("Total price of all books: " + total + " tg");

        System.out.println();
        System.out.println("=== STATIC ===");
        System.out.println("Total books created: " + Book.getCount());

        sc.close();
    }
}