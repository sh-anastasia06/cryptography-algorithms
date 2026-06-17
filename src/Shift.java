public class Shift {
    public static String encipher(String s, int k) {
        StringBuilder encrypted = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char symbol = s.charAt(i);
            if (symbol >= 'A' && symbol <= 'Z') {
                int newIndex = (symbol - 'A' + (k % 26) + 26) % 26; // normalizing + negative k processing
                encrypted.append((char) ('A' + newIndex));
            } else if (symbol >= 'a' && symbol <= 'z') {
                int newIndex = (symbol - 'a' + (k % 26) + 26) % 26;
                encrypted.append((char) ('a' + newIndex));
            } else {
                encrypted.append(symbol);
            }
        }
        return encrypted.toString();
    }
}
