// Part 2, Task 3: Memory Lab (Pass-by-Value Proof)

class PassByValueTest {

    void swap(int a, int b) {
        int temporary = a;
        a = b;
        b = temporary;
        System.out.println("Inside swap(): a = " + a + ", b = " + b);
    }

    void changeName(Student s) {
        s.name = "Changed";
    }

    void replaceStudent(Student s) {
        s = new Student("New Person");
        System.out.println("Inside replaceStudent(): " + s.name);
    }

    /*
     * Java passes arguments by value, so swap() only changes its local copies
     * of the two integer values and the original variables stay unchanged.
     * changeName() works because the copied reference still points to the same
     * Student object, so changing its field is visible to the caller.
     * replaceStudent() changes only its local copy of the reference, so the
     * caller's variable continues to point to the original Student object.
     */
}
