// Lab work 4: Behaviors & Memory Logic
// Part 1: Syntax & Logic Drills (Drill1-Drill10)

class Lab4Drills {

    // Drill1: The Forbidden Access
    String name = "Alex";

    // This code does NOT compile:
    // static void printName() {
    //     System.out.println(name);
    // }
    // Exact javac error:
    // non-static variable name cannot be referenced from a static context
    // Fix: create an object and access its field, or make the field static.

    // Drill2: Varargs Math
    static int sum(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    // Drill3: Varargs Rule-breaker
    // This declaration does NOT compile:
    // void test(int... nums, String s) { }
    // Error: varargs parameter must be the last parameter.
    // A varargs parameter must always be the final parameter in a method.

    // Drill4: The Default Ghost
    // Once a constructor with a String parameter is declared,
    // Java no longer supplies the no-argument default constructor.
    static class MyClass {
        MyClass(String text) {
            System.out.println(text);
        }
    }
    // This does NOT compile:
    // MyClass object = new MyClass();
    // Error: constructor MyClass cannot be applied to given types;
    // required: String; found: no arguments.

    // Drill5: Constructor Chain
    static class ConstructorChain {
        ConstructorChain() {
            this("Constructor chain started");
        }

        ConstructorChain(String message) {
            System.out.println(message);
        }
    }

    // Drill6: Static Call Practice
    static void staticCalls() {
        double root = Math.sqrt(144);
        int number = Integer.parseInt("100");
        System.out.println("Square root: " + root);
        System.out.println("Parsed number: " + number);
        // Both sqrt() and parseInt() are static class methods.
    }

    // Drill7: Final Parameter
    static void change(final int x) {
        // x = 10; // Compile-time error: cannot assign a value to final variable x.
        System.out.println("Final parameter: " + x);
    }

    // Drill8: The Identity Crisis
    void printThis() {
        System.out.println("this = " + this);
        // Output looks like ClassName@ followed by a hexadecimal hash code.
    }

    // Drill9: Main Location
    // The public static void main method is in the separate Main.java file.
    // Java can run a project when main is in another class, as long as
    // that class is compiled and selected as the entry point.

    // Drill10: Shadowing Fix
    static class ShadowingExample {
        int value;

        ShadowingExample(int value) {
            this.value = value;
        }

        void setValue(int value) {
            this.value = value;
        }
    }

    static void runDrills() {
        System.out.println("=== Part 1: Syntax & Logic Drills ===");

        System.out.println("Drill1: See static/non-static error explanation in comments.");

        System.out.println("Drill2: sum(1, 2, 3, 4) = " + sum(1, 2, 3, 4));

        System.out.println("Drill3: See varargs rule explanation in comments.");

        MyClass myObject = new MyClass("Drill4: Constructor with String parameter.");
        System.out.println("Drill4: No-argument constructor is not available.");

        new ConstructorChain();

        System.out.println("Drill6:");
        staticCalls();

        change(5);

        System.out.println("Drill8:");
        new Lab4Drills().printThis();

        System.out.println("Drill9: Main method is located in Main.java.");

        ShadowingExample example = new ShadowingExample(10);
        example.setValue(25);
        System.out.println("Drill10: value = " + example.value);
    }
}
