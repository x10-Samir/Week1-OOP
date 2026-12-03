package Workshop;

class Book {

    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
}

public class question11 {
    public static void main(String[] args) {

        Book b1 = new Book("Java Basics", "John", 2024);

        System.out.println(b1);
    }
}