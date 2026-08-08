public class UniqueLetterHunt {
    public static char findFirstNonRepeatingChar(String text) {
        int[] freq = new int[256];
        for (char c : text.toCharArray()) {
            freq[c]++;
        }
        for (char c : text.toCharArray()) {
            if (freq[c] == 1) {
                return c;
            }
        }
        return '\0'; 
    }

    public static void main(String[] args) {
        String[] inputs = {"swiss", "aabbcc"};
        for (String input : inputs) {
            char result = findFirstNonRepeatingChar(input);
            System.out.print("Input: \"" + input + "\" | Output: ");
            if (result != '\0') {
                System.out.println("First Non-Repeating Character: '" + result + "'");
            } else {
                System.out.println("No Non-Repeating Character Found");
            }
        }
    }
}
