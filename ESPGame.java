/*
* Class: CMSC203 CRN 20813
* Instructor: Dr. Ahmed Tarek
* Description: Write a program that tests your ESP (extrasensory perception). Create a list of the seven names of
colors. The program should randomly select the name of a color from your list of words.
* Due: 09/17/2025
* Platform/compiler: Eclipse
* I pledge that I have completed the programming assignment
* independently. I have not copied the code from a student or
* any source. I have not given my code to any student.
* Print your Name here: Kevin Alvear Pozo
*/

package kAlvearPozo_Assignment1;
import java.util.Scanner;
import java.util.Random;

public class ESPGame {

	public static void main(String[] args) {
		
		//Color constants
		final String COLOR_RED = "Red";
		final String COLOR_GREEN = "Green";
		final String COLOR_BLUE = "Blue";
		final String COLOR_ORANGE = "Orange";
		final String COLOR_YELLOW = "Yellow";
		final String COLOR_PURPLE = "Purple";
		final String COLOR_PINK = "Pink";
		// Create Scanner and Random objects
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Prompt for student info
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Describe yourself: ");
        String description = input.nextLine();

        System.out.print("Enter due date (MM/DD/YY): ");
        String dueDate = input.nextLine();

        System.out.println("CMSC203 Assignment1: Test your ESP skills!");

        // Initialize counter for correct guesses
        int correctGuesses = 0;

        // Game loop: 11 rounds
        for (int round = 1; round <= 11; round++) {
            System.out.println("Round " + round +"\n");
            System.out.println("I am thinking of a color.");
            System.out.println("Is it Red, Green, Blue, Orange, Yellow, Purple or Pink?");
            System.out.print("Enter your guess: ");

            // Generate random color (0–6)
            int colorNumber = random.nextInt(7);
            String selectedColor = "";

            if (colorNumber == 0)
                selectedColor = COLOR_RED;
            else if (colorNumber == 1)
                selectedColor = COLOR_GREEN;
            else if (colorNumber == 2)
                selectedColor = COLOR_BLUE;
            else if (colorNumber == 3)
                selectedColor = COLOR_ORANGE;
            else if (colorNumber == 4)
                selectedColor = COLOR_YELLOW;
            else if (colorNumber == 5)
                selectedColor = COLOR_PURPLE;
            else if (colorNumber == 6)
                selectedColor = COLOR_PINK;

            // Read and validate user guess
            String userGuess = input.nextLine();

            while (!userGuess.equalsIgnoreCase(COLOR_RED)
                    && !userGuess.equalsIgnoreCase(COLOR_GREEN)
                    && !userGuess.equalsIgnoreCase(COLOR_BLUE)
                    && !userGuess.equalsIgnoreCase(COLOR_ORANGE)
                    && !userGuess.equalsIgnoreCase(COLOR_YELLOW)
                    && !userGuess.equalsIgnoreCase(COLOR_PURPLE)
                    && !userGuess.equalsIgnoreCase(COLOR_PINK)) {

                System.out.println("You entered incorrect color. Is it Red, Green, Blue, Orange, Yellow, Purple or Pink?");
                System.out.print("Enter your guess again: ");
                userGuess = input.nextLine();
            }

            // Compare guess to selected color
            if (userGuess.equalsIgnoreCase(selectedColor)) {
                correctGuesses++;
            }

            System.out.println("\nI was thinking of " + selectedColor + ".");
        }

        // Game over, show results
        System.out.println("\nGame Over\n");
        System.out.println("You guessed " + correctGuesses + " out of 11 colors correctly.");

        // Print user info
        System.out.println("Student Name: " + name);
        System.out.println("User Description: " + description);
        System.out.println("Due Date: " + dueDate);
        
		// To terminate the background running thread.
		System.exit(0);

	}

}
