import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RunLengthEncoding {

    /**
     * Encodes the input string using Run Length Encoding.
     *
     * @param input the string to encode
     * @return the run-length encoded string
     */
    public static String encode(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder encoded = new StringBuilder();
        char currentChar = input.charAt(0);
        int count = 1;

        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == currentChar) {
                count++;
            } else {
                encoded.append(currentChar).append(count);
                currentChar = input.charAt(i);
                count = 1;
            }
        }

        // Append last character group
        encoded.append(currentChar).append(count);

        return encoded.toString();
    }

    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in)
        );

        try {
            System.out.print("Enter string to encode: ");
            String input = reader.readLine();

            String result = encode(input);
            System.out.println("Encoded result: " + result);

        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }
}
