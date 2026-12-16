// Part 4: Final Blueprint - Book class

class Book {
    final String isbn;
    final String title;

    Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    void displayInfo() {
        System.out.println("ISBN: " + isbn + ", title: " + title);
    }
}
