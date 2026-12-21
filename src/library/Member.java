package library;

public class Member {
    private String name;
    private int age;
    private int borrowedBooks;

    public Member() {
        this.name = "Unknown";
        this.age = 18;
        this.borrowedBooks = 0;
    }

    public Member(String name, int age, int borrowedBooks) {
        this.name = name;
        this.age = age;
        this.borrowedBooks = borrowedBooks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 6 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Age must be between 6 and 100!");
        }
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks) {
        if (borrowedBooks >= 0) {
            this.borrowedBooks = borrowedBooks;
        } else {
            System.out.println("Borrowed books cannot be negative!");
        }
    }

    public boolean canBorrow() {
        return borrowedBooks < 3;
    }

    public void borrow(Book book) {
        if (!canBorrow()) {
            System.out.println(name + " cannot borrow more than 3 books.");
        } else if (book.isAvailable()) {
            book.borrowBook();
            borrowedBooks++;
        } else {
            System.out.println(book.getTitle() + " is not available.");
        }
    }

    public void info() {
        System.out.println(name + " | age: " + age + " | borrowed books: " + borrowedBooks);
    }
}