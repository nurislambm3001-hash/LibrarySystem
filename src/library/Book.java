package library;

public class Book {
    private String title;
    private int pages;
    private double price;
    private boolean available;
    private static int count = 0;

    public Book() {
        this.title = "Unknown";
        this.pages = 0;
        this.price = 0.0;
        this.available = true;
        count++;
    }

    public Book(String title, int pages, double price, boolean available) {
        this.title = title;
        this.pages = pages;
        this.price = price;
        this.available = available;
        count++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Pages must be positive!");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative!");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getDiscountPrice() {
        return price * 0.9;
    }

    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println(title + " is borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    public static int getCount() {
        return count;
    }

    public void info() {
        System.out.println(title + " | " + pages + " pages | " + price + " tg | available: " + available);
    }
}