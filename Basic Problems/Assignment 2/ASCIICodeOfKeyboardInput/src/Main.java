import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to ASCIICodeOfKeyboardInput!");
        ASCIICodeOfKeyboardInput();
    }

    public static void ASCIICodeOfKeyboardInput() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the character: ");
        char ch = sc.next().charAt(0);
        System.out.println("ASCII Code of the character: " + (int)ch);
        sc.close();
    }
}