public class Pig {

    /*
     * Create a method "pigLatin" that takes a string consisting of one or more
     * all-lowercase words separated by spaces. It should return a new string
     * converted to "pig Latin," where each word has its first letter moved to
     * the back and the letters "ay" are added to the end of the word. However,
     * words starting with a vowel (a, e, i, o, or u) should not be altered.
     *
     * Examples:
     *
     * pigLatin("something") should return "omethingsay"
     * pigLatin("awesome") should return "awesome" (words starting with a vowel
     * should not be altered)
     * pigLatin("latin is a hard language") should return
     * "atinlay is a ardhay anguagelay"
     * pigLatin("y") should return "yay"
     * pigLatin("e") should return "e"
     */
    public static void main(String[] args) {
        // Test cases
        assertEqual(1, pigLatin("something"), "omethingsay");
        assertEqual(2, pigLatin("awesome"), "awesome");
        assertEqual(3, pigLatin("latin is a hard language"), "atinlay is a ardhay anguagelay");
        assertEqual(4, pigLatin("y"), "yay");
        assertEqual(5, pigLatin("e"), "e");
    }

    // Implement your solution here!
    public static String pigLatin(String sentence) {

        // Create new list
        String[] words = sentence.split(" ");

        // Create a empty result string
        String result = "";

        // Create variable for index
        int index = 0;

        // Loop through every word in the list
        for (String str : words) {

            // Check to see if the word starts with a vowel
            char c = str.charAt(0);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                result += str;
            } else {

                // Create an empty temporary string
                String tempPig = "";

                // Loop through every char in sentence except for the first one
                for (int i = 1; i < str.length(); i++) {
                    tempPig += str.charAt(i);
                }

                // Adds the first char of sentence to the end of pig, and then add "ay"
                result += tempPig + c + "ay";
            }

            // Add a space if it is not the last word
            if (index < words.length - 1) {
                result += " ";
            }
            index++;
        }

        // Return result
        return result;
    }

    // Method to help with testing, you do not need to read this.
    public static void assertEqual(int testNumber, String actual, String expected) {
        if (!expected.equals(actual)) {
            System.out
                    .println("Test " + testNumber + " failed! Expected: '" + expected + "', but got: '" + actual + "'");
        } else {
            System.out.println("Test " + testNumber + " passed!");
        }
    }
}
