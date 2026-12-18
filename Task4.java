public class Task4 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("I like Pythin");
        int index = text.indexOf("Pythin") + 4;
        text.setCharAt(index, 'o');
        System.out.println(text);

    }
}
