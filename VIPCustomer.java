public class VIPCustomer {
    public static String validateCustomerId(String customerId) {
        if (customerId.startsWith("VIP-")) {
            return "VIP Customer";
        }
        return "Regular Customer";
    }

    public static void main(String[] args) {
        String[] inputs = {"VIP-4589", "CUS-4589"};
        for (String input : inputs) {
            System.out.println("Input: \"" + input + "\" | Output: " + validateCustomerId(input));
        }
    }
}
