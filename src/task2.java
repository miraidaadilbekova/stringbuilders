public class task2 {
    public static void main(String[] args){
        StringBuilder sentence = new StringBuilder("I love programming!");
        int index = sentence.indexOf("programming");
        if (index != -1) {
            sentence.insert(index, "Java ");
        }
        System.out.println(sentence.toString());

    }
}
