package Complexity;

public class Classroom {
    public static void main(String[] args) {
        int n = 10;  // Number of Students
        int steps = 0;  // Steps taken to reach the final state

        //Situation A: Good Morning
        System.out.println("Good Morning, Class!");
        steps++;
        System.out.println("Steps taken: " + steps);

        //Situation B: Students Attendacne
        steps = 0;
        for (int i = 1; i <= n; i++) {
         System.out.println("Student " + i + " ? ");
            steps++;
        }
        System.out.println("Steps taken: " + steps);
    }
}