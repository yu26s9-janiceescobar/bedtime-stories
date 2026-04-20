package com.pluralsight;
import com.pluralsight.ui.Console;
public class Stories {
    public static void main(String[] args) {
        int input;
        String story;

        Console.displayStoryOptions();
        try {
            input = Console.promptForInt("What story would you like to read? ");
            switch (input) {
                case 1:
                    story = "goldilocks.txt";
                    Console.readBook(story);
                    break;
                case 2:
                    story = "hansel_and_gretel.txt";
                    Console.readBook(story);
                    break;
                case 3:
                    story = "mary_had_a_little_lamb.txt";
                    Console.readBook(story);
                    break;
                default:
                    Console.errorMessage();
                    break;
            }
        } catch (Exception e) {
            Console.errorMessage();
        }
    }
}
