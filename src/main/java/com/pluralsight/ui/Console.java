package com.pluralsight.ui;
import java.util.*;
import java.io.*;

public class Console {
    public static Scanner scanner = new Scanner(System.in);
    public static String promptForString(String prompt){
        System.out.print(prompt);
        return scanner.nextLine();
    }
    public static int promptForInt(String prompt){
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine());
    }
    public static void errorMessage(){
        System.out.println("Oops! Try again!");
    }
    public static void displayStoryOptions(){
        System.out.println("""
                1 - Goldilocks and the Three Bears.
                2 - Hansel and Gretel.
                3 - Mary had a Little Lamb.""");
    }
    public static void readBook(String story) {
        try {
            FileReader fileReader = new FileReader(story);
            BufferedReader bufReader = new BufferedReader(fileReader);
            String input;
            while ((input = bufReader.readLine()) != null) {
                System.out.println(input);
            }
            bufReader.close();
        }
        catch (IOException e){
            System.out.print("Error");
        }
    }
}

