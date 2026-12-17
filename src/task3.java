public class task3 {
        public static void main(String[] args) {
            StringBuilder text = new StringBuilder("Hello beautiful world");
            int startIndex = text.indexOf("beautiful ");
            if (startIndex != -1) {
                text.delete(startIndex, startIndex + "beautiful ".length());
            }
            System.out.println(text.toString());
        }
    }
}
