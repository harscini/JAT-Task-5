package task5;
import java.util.*;

public class NumPattern {
    public static void main(String[] args) {
        int rows = 4; // Number of rows for the triangle
        int num=1;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                num++;
            }
            System.out.println(); // Move to the next line
        }
    }
}

