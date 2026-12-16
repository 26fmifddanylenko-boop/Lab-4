// Part 4: Final Blueprint - Library class

import java.util.Arrays;

class Library {
    static int totalBooks = 0;

    private Book[] collection = new Book[0];

    void addBooks(Book... newBooks) {
        if (newBooks == null || newBooks.length == 0) {
            return;
        }

        collection = Arrays.copyOf(collection, collection.length + newBooks.length);

        for (int i = 0; i < newBooks.length; i++) {
            collection[collection.length - newBooks.length + i] = newBooks[i];
            totalBooks++;
        }
    }

    void printBooks() {
        for (Book book : collection) {
            book.displayInfo();
        }
    }
}
