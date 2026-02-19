/**
 * OOPSBannerApp UC7 - Store Character Pattern in a Class
 * * This application encapsulates character-to-pattern mappings in a class.
 * It retrieves and displays the "OOPS" banner using these mappings for
 * enhanced modularity.
 */
public class OOPSBannerApp {

    /**
     * Inner class for storing character-to-pattern mappings.
     */
    static class CharacterPatternMap {
        private Character character;
        private String[] pattern;

        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public Character getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Initializes an array of CharacterPatternMap objects for 'O', 'P', 'S', and ' '.
     */
    public static CharacterPatternMap[] createCharacterPatternMaps() {
        CharacterPatternMap[] charMaps = new CharacterPatternMap[4];

        charMaps[0] = new CharacterPatternMap('O', new String[]{
            "  ###  ",
            " #   # ",
            " #   # ",
            " #   # ",
            " #   # ",
            " #   # ",
            "  ###  "
        });

        charMaps[1] = new CharacterPatternMap('P', new String[]{
            " ##### ",
            " #    #",
            " #    #",
            " ##### ",
            " #     ",
            " #     ",
            " #     "
        });

        charMaps[2] = new CharacterPatternMap('S', new String[]{
            "  #### ",
            " #     ",
            " #     ",
            "  ###  ",
            "     # ",
            "     # ",
            " ####  "
        });

        charMaps[3] = new CharacterPatternMap(' ', new String[]{
            "       ",
            "       ",
            "       ",
            "       ",
            "       ",
            "       ",
            "       "
        });

        return charMaps;
    }

    /**
     * Searches for a character pattern. Defaults to space if not found.
     */
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (Character.toUpperCase(ch) == map.getCharacter()) {
                return map.getPattern();
            }
        }
        // Recursive fallback to space pattern (charMaps[3]) if character not found
        return getCharacterPattern(' ', charMaps);
    }

    /**
     * Renders the banner horizontally by combining lines of characters.
     */
    public static void printMessage(String message, CharacterPatternMap[] charMaps) {