public class TypingAccuracyChecker {
    public static void checkTypingAccuracy(String original, String typed) {
        int matched = 0;
        int mismatchIndex = -1;

        for (int i = 0; i < original.length(); i++) {
            if (original.charAt(i) == typed.charAt(i)) {
                matched++;
            } else if (mismatchIndex == -1) {
                mismatchIndex = i;
            }
        }

        double accuracy = ((double) matched / original.length()) * 100;
        System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | ", matched, original.length(), accuracy);

        if (mismatchIndex != -1) {
            System.out.printf("First Mismatch at position %d ('%c' vs '%c')\n", 
                    mismatchIndex + 1, original.charAt(mismatchIndex), typed.charAt(mismatchIndex));
        } else {
            System.out.println("No Mismatches");
        }
    }

    public static void main(String[] args) {
        checkTypingAccuracy("hello world", "hello worlt");
        checkTypingAccuracy("coding", "coding");
    }
}
