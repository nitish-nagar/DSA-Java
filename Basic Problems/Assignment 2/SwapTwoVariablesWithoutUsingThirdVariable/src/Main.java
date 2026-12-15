import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to SwapTwoVariablesWithoutUsingThirdVariable!");
        SwapTwoVariablesWithoutUsingThirdVariable();
    }

    public static void SwapTwoVariablesWithoutUsingThirdVariable() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first variable: ");
        int a = sc.nextInt();
        System.out.println("Enter the second variable: ");
        int b = sc.nextInt();
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After swapping: a = " + a + ", b = " + b);
        sc.close();
    }
}