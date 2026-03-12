public class OOPSBannerAppUC7 {

    /**
     * Inner Static Class to store character and pattern
     */
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        /**
         * Constructor
         * 
         * @param character character to store
         * @param pattern   banner pattern for the character
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter for character
         * 
         * @return stored character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter for pattern
         * 
         * @return banner pattern array
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        // Create pattern objects
        CharacterPatternMap O = new CharacterPatternMap('O', new String[] {
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        });

        CharacterPatternMap P = new CharacterPatternMap('P', new String[] {
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });

        CharacterPatternMap S = new CharacterPatternMap('S', new String[] {
                " ****** ",
                "*       ",
                "*       ",
                " *****  ",
                "      * ",
                "*     * ",
                " *****  "
        });

        // Store patterns in array
        CharacterPatternMap[] patterns = { O, O, P, S };

        // Print banner using StringBuilder
        for (int i = 0; i < 7; i++) {
            StringBuilder line = new StringBuilder();

            for (CharacterPatternMap pattern : patterns) {
                line.append(pattern.getPattern()[i]).append(" ");
            }

            System.out.println(line);
        }
    }
}