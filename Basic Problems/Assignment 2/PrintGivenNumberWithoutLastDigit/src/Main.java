import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to PrintGivenNumberWithoutLastDigit!");
        PrintGivenNumberWithoutLastDigit();
    }

    public static void PrintGivenNumberWithoutLastDigit() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a = sc.nextInt();
        int lastDigit = Math.abs(a % 10);
        int numberWithoutLastDigit = (a - lastDigit) / 10;
        System.out.println("Number without the Last Digit: " + numberWithoutLastDigit);
        sc.close();
    }
}