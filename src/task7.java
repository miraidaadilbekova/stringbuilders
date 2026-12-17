import java.util.Scanner;
public class task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your sentence: ");
        String input = scanner.nextLine();
        StringBuilder text = new StringBuilder(input);
        for (int i = 0; i < text.length(); ) {
            if (text.charAt(i) == ' '){
                text.deleteCharAt(i);
            } else {
                i++;
            }
        }
        System.out.println("Result: " + text.toString());
        scanner.close();
    }
}
