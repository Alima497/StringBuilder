public class Task2 {
    public static void main(String[] args) {
        StringBuilder sentence = new StringBuilder("I love programming ") ;
        int position = sentence.indexOf("programming");
        sentence.insert(position, "Java ");
        System.out.println(sentence);
    }
}
