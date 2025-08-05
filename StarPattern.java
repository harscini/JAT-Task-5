package task5;
import java.util.Scanner;

public class StarPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows for the hourglass: ");
        int n = scanner.nextInt();

//        // Upper part of the hourglass
//        for (int i = 0; i < n; i++) {
//            // Print leading spaces
//            for (int j = 0; j < i; j++) {
//                System.out.print(" ");
//            }
//            // Print stars and spaces
//            for (int j = 0; j < 2 * (n - i) - 1; j++) {
//                if (j == 0 || j == 2 * (n - i) - 2) {
//                    System.out.print("*");
//                } else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }
//
//        // Lower part of the hourglass
//        for (int i = 1; i < n; i++) {
//            // Print leading spaces
//            for (int j = 0; j < n - i - 1; j++) {
//                System.out.print(" ");
//            }
//            // Print stars and spaces
//            for (int j = 0; j < 2 * i + 1; j++) {
//                if (j == 0 || j == 2 * i) {
//                    System.out.print("*");
//                } else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Print '*' if it's on either diagonal
                if (j == i || j == n - i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Move to next line
        }


        scanner.close();
    }
}
