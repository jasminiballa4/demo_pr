import java.util.HashMap;

/**
 * OOPSBannerApp - Use Map for Character Patterns and Render via Function
 * * This use case extends the previous version by utilizing advanced OOP concepts 
 * such as the Collections Framework to manage character patterns in a more flexible 
 * and efficient manner.
 */
public class OOPSBannerApp {

    /**
     * Creates a HashMap containing ASCII art patterns for supported characters.
     * Each character is mapped to an array of strings representing the lines of the pattern.
     * * @return a HashMap where keys are characters and values are String arrays.
     */
    public static HashMap<Character, String[]> createCharacterMap() {
        HashMap<Character, String[]> charMap = new HashMap<>();

        // Populate charMap with patterns for 'O', 'P', 'S'
        charMap.put('O', new String[]{
            "  ###  ",
            " #   # ",
            " #   # ",
            " #   # ",
            " #   # ",
            " #   # ",
            "  ###  "
        });

        charMap.put('P', new String[]{
            " ##### ",
            " #    #",
            " #    #",
            " ##### ",
            " #     ",
            " #     ",
            " #     "
        });

        charMap.put('S', new String[]{
            "  #### ",
            " #     ",
            " #     ",
            "  ###  ",
            "     # ",
            "     # ",
            " ####  "
        });

        return charMap;
    }

    /**
     * Displays a banner message using the provided character map.
     * Renders the input message by iterating through each line of the patterns 
     * and horizontally concatenating the corresponding lines.
     * * @param message The String message to display as a banner.
     * @param charMap A HashMap containing character patterns.
     */
    public static void displayBanner(String message, HashMap<Character, String[]> charMap) {
        // Getting pattern height. Assuming all patterns have the same height.
        int patternHeight = charMap.get('O').length;

        // Loop through each line of the pattern height and build the banner line
        for (int line = 0; line < patternHeight; line++) {
            StringBuilder sb = new StringBuilder();
            for (char ch : message.toCharArray()) {
                // Retrieve pattern for the character
                String[] pattern = charMap.get(ch);
                if (pattern != null) {
                    sb.append(pattern[line]).append("  "); // Adding space between characters
                }
            }
            System.out.println(sb.toString());
        }
    }

    /**
     * Main entry point of the application.
     * Initializes the character map, defines a message, and displays it as an ASCII art banner.
     */
    public static void main(String[] args) {
        // Create the character map
        HashMap<Character, String[]> charMap = createCharacterMap();
        
        // Define the message to be displayed
        String message = "OOPS";
        
        // Display the banner
        displayBanner(message, charMap);
    }
}