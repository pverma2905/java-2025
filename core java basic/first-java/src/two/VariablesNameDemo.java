package two;

public class VariablesNameDemo {
    public static void main(String[] args) {
        int age = 25;
        int studentCount = 100;
        int _score = 95;          // legal but not recommended
        int $total = 500;         // legal but not recommended
        int gearRatio = 6;
        final int MAX_SPEED = 120; // constant naming convention

        System.out.println("Age:-"+age);
        System.out.println("Student Count "+studentCount);
        System.out.println("Gear Ratio "+gearRatio);
        System.out.println("Max Speed "+120);

        // ❌ INVALID variable names (uncomment to see compiler errors)
        /*
        int 2fast = 50;          // ❌ cannot start with a digit
        int student-count = 40;  // ❌ hyphens not allowed
        int total marks = 100;   // ❌ spaces not allowed
        int for = 5;             // ❌ 'for' is a keyword
        int @rate = 10;          // ❌ '@' not allowed
        int class = 1;           // ❌ reserved keyword
        */

        // ✅ Example showing case-sensitivity
        int number = 10;
        int Number = 20;  // different variable (case-sensitive)
        System.out.println("number = " + number);
        System.out.println("Number = " + Number);

    }
}
