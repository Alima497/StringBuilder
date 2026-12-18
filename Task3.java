public class Task3 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Hello beautiful world" );
        int start = text.indexOf("beautiful");
        int end = start + "beautiful".length()+1;
        text.delete(start, end);
        System.out.println(text);
    }
}
