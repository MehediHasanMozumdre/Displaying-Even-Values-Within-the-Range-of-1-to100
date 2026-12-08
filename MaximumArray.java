import java.util.Scanner;

public class MaximumArray {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] values = new int[5];

        for (int i = 0; i < values.length; i++) {
            System.out.print("Value " + (i + 1) + ": ");
            values[i] = input.nextInt();
        }

        int maximum = values[0];

        for (int i = 1; i < values.length; i++) {

            maximum = Math.max(maximum, values[i]);
        }

        System.out.println("Maximum value = " + maximum);

        input.close();
    }
}
