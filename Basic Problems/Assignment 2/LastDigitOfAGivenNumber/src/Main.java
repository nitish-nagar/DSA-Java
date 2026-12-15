import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to LastDigitOfAGivenNumber!");
        LastDigitOfAGivenNumber();
    }

    public static void LastDigitOfAGivenNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a = sc.nextInt();
        int lastDigit = Math.abs(a % 10);
        System.out.println("Last Digit of the number: " + lastDigit);
        sc.close();
    }
}