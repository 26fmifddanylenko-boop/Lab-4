// Part 2, Task 1: University Counter
// Also used in Part 2, Task 3: Memory Lab.

class Student {
    String name;
    int id;

    static int studentCount = 0;

    Student(String name) {
        this.name = name;
        studentCount++;
        this.id = studentCount;
    }
}
