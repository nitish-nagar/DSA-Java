import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to SwapTwoVariables!");
        swapTwoVariables();
    }

    public static void swapTwoVariables() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first variable: ");
        int a = sc.nextInt();
        System.out.print("Enter the second variable: ");
        int b = sc.nextInt();
        System.out.print("\nBefore swapping: a = " + a + ", b = " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.print("\nAfter swapping: a = " + a + ", b = " + b);
        sc.close();
    }
}