import java.util.Scanner;
public class Task8 {
    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in) ;
        System.out.println("Enter text: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());
        for ( int i = 0; i<text.length(); i++) {
            char c = text.charAt(i);
            if (c>= '0' && c<='9'){
                text.setCharAt(i, '*') ;
            }
        }
        System.out.println("Result: " + text);
        scanner.close();
    }
}
