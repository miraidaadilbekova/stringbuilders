public class task4 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("I like Pythin");
        int typoIndex = text.indexOf("Pythin");
        if (typoIndex != -1) {
            text.setCharAt(typoIndex + 4, 'o');
        }
        System.out.println(text.toString());
    }
}

