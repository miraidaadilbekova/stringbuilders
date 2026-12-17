import java.util.Scanner;
public class task9 {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       StringBuilder editorText = new StringBuilder("Hello");
       int choice;
       do {
           System.out.println("TEXT EDITOR");
           System.out.println("1. Append text");
           System.out.println("2. Insert text");
           System.out.println("3. Delete character");
           System.out.println("4. Reverse text");
           System.out.println("5. Show text");
           System.out.println("6. Exit");
           System.out.print("Choose an option(1-6: ");
           choice = scanner.nextInt();
           scanner.nextLine();
           if (choice == 1) {
               System.out.print("Enter text to append: ");
               String toAppend = scanner.nextLine();
               editorText.append(toAppend);
               System.out.println("Current text: " + editorText.toString());
           } else if (choice == 2) {
               int maxPos = editorText.length();
               System.out.print("Enter position (0 to " + maxPos + "): ");
               int pos = scanner.nextInt();
               scanner.nextLine();
               if (pos < 0 || pos > maxPos) {
                   System.out.println("Invalid index! Must be between 0 and " + maxPos + ".");
               } else {
                   System.out.print("Enter text to insert: ");
                   String toInsert = scanner.nextLine();
                   editorText.insert(pos, toInsert);
                   System.out.println("Current text: " + editorText.toString());
               }
           } else if (choice == 3) {
               int maxIndex = editorText.length();
               if (maxIndex < 0) {
                   System.out.println("Text is empty. Nothing to delete.");
               } else {
                   System.out.print("Enter character index to delete(0 to " + maxIndex + "): ");
                   int index = scanner.nextInt();
                   scanner.nextLine();
                   if (index < 0 || index > maxIndex) {
                       System.out.println("Invalid index! Must be between 0 and " + maxIndex + ".");
                   } else {
                       editorText.deleteCharAt(index);
                       System.out.println("Current text: " + editorText.toString());
                   }
               }
           } else if (choice == 4) {
               editorText.reverse();
               System.out.println("Reversed text: " + editorText.toString());
           } else if (choice == 5) {
               System.out.println("Current text: " + editorText.toString());
           } else if (choice == 6) {
               System.out.println("Exiting text editor...");
           } else {
               System.out.println("Invalid option. Please choose a number between 1 to 6.");
           }
       } while ( choice != 6);
       scanner.close();
       }
    }
}
