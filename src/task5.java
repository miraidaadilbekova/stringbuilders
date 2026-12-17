import java.util.Scanner;
public class task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter word: ");
        String word = scanner.next();
        StringBuilder reversedBuilder = new StringBuilder(word);
        reversedBuilder.reverse();
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + reversedBuilder.toString());
        scanner.close();
    }
}

