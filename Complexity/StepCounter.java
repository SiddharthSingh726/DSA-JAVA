package Complexity;

public class StepCounter {
    public static void main(String [] args) {
        int n = 3;
        int steps = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print(i * j + " ");
                steps++;
            }
            System.out.println();
        }
        System.out.println("Steps taken: " + steps);
    }
}
