package library;

public class Library {
    private String name;
    private String city;
    private int totalBooks;
    private boolean open;

    public Library() {
        this.name = "Unknown Library";
        this.city = "Unknown";
        this.totalBooks = 0;
        this.open = false;
    }

    public Library(String name, String city, int totalBooks, boolean open) {
        this.name = name;
        this.city = city;
        this.totalBooks = totalBooks;
        this.open = open;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(int totalBooks) {
        if (totalBooks >= 0) {
            this.totalBooks = totalBooks;
        } else {
            System.out.println("Total books cannot be negative!");
        }
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public void addBooks(int amount) {
        if (amount > 0) {
            totalBooks = totalBooks + amount;
            System.out.println(amount + " books added to " + name + ".");
        } else {
            System.out.println("Amount must be positive!");
        }
    }

    public boolean isLarge() {
        return totalBooks >= 1000;
    }

    public void info() {
        System.out.println(name + " | " + city + " | books: " + totalBooks + " | open: " + open);
    }
}