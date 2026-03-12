import java.util.HashMap;
import java.util.Map;

public class OOPSBannerAppUC8 {

    // Method to create and return character pattern map
    public static Map<Character, String[]> createCharacterPatterns() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[] {
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        });

        map.put('P', new String[] {
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });

        map.put('S', new String[] {
                " ****** ",
                "*       ",
                "*       ",
                " *****  ",
                "      * ",
                "*     * ",
                " *****  "
        });

        return map;
    }

    // Method to render banner message
    public static void printBanner(String message, Map<Character, String[]> patterns) {

        for (int i = 0; i < 7; i++) {

            StringBuilder line = new StringBuilder();

            for (char ch : message.toCharArray()) {
                String[] pattern = patterns.get(ch);
                line.append(pattern[i]).append(" ");
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {

        Map<Character, String[]> patterns = createCharacterPatterns();

        String message = "OOPS";

        printBanner(message, patterns);
    }
}
