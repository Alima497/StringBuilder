import java.util.Scanner;
public class Task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in) ;
        System.out.println("Enter your sentence: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());
        int i = 0;
        while (i<text.length()) {
            if ( text.charAt(i) == ' ') {
                text.deleteCharAt(i);
            } else {
                i++;
            }
        }
        System.out.println("Result: "+text);
        scanner.close();
    }
}
