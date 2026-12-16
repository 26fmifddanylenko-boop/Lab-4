// Lab work 4 - Main controller
// Run this class to see all demonstrations.

public class Main {

    public static void main(String[] args) {
        Lab4Drills.runDrills();

        // Part 2, Task 1: University Counter
        System.out.println("\n=== University Counter ===");
        Student lastStudent = null;

        for (int i = 1; i <= 5; i++) {
            lastStudent = new Student("Student " + i);
        }

        System.out.println("Last student ID: " + lastStudent.id); // Expected: 5
        System.out.println("Total students: " + Student.studentCount);

        // Part 2, Task 2: Bank Account
        System.out.println("\n=== Bank Account ===");
        BankAccount account = new BankAccount("UA123456789", 500.0);
        account.deposit(200.0);
        account.deposit(-50.0); // Ignored because amount is negative.
        account.withdraw(100.0);
        account.withdraw(1000.0); // Prints Insufficient funds.
        System.out.println("Account number: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());

        // account.accountNumber = "NEW-NUMBER";
        // Compile-time error: accountNumber has private access and is final.
        // The account number cannot be changed after object creation.

        // Part 2, Task 3: Memory Lab
        System.out.println("\n=== Pass-by-Value Test ===");
        int first = 10;
        int second = 20;
        PassByValueTest test = new PassByValueTest();

        System.out.println("Before swap: first = " + first + ", second = " + second);
        test.swap(first, second);
        System.out.println("After swap: first = " + first + ", second = " + second);

        Student originalStudent = new Student("Original");
        System.out.println("Before changeName: " + originalStudent.name);
        test.changeName(originalStudent);
        System.out.println("After changeName: " + originalStudent.name);

        System.out.println("Before replaceStudent: " + originalStudent.name);
        test.replaceStudent(originalStudent);
        System.out.println("After replaceStudent: " + originalStudent.name);

        // Part 4: Final Blueprint Project
        System.out.println("\n=== Library System ===");
        Library firstLibrary = new Library();
        Library secondLibrary = new Library();

        firstLibrary.addBooks(
                new Book("978-0000000001", "Java Basics"),
                new Book("978-0000000002", "Learning Programming")
        );

        secondLibrary.addBooks(
                new Book("978-0000000003", "Object-Oriented Java"),
                new Book("978-0000000004", "Memory and Methods")
        );

        System.out.println("First library:");
        firstLibrary.printBooks();

        System.out.println("Second library:");
        secondLibrary.printBooks();

        System.out.println("Total books in all libraries: " + Library.totalBooks);
    }
}
