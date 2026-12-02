package org.example;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		MorseCode morseCode = new MorseCode();

		boolean running = true;

		while (running) {


			System.out.println("\n================================");
			System.out.println("      MORSE CODE CONVERTER");
			System.out.println("================================");
			System.out.println("1. English to Morse code");
			System.out.println("2. Morse code to English");
			System.out.println("3. Exit");
			System.out.println("--------------------------------");
			System.out.print("Choose an option: ");

			String choice = scanner.nextLine();


			switch (choice) {
				case "1" -> {

					System.out.print("\nEnter English text: ");
					String text = scanner.nextLine();

					String result = morseCode.convertToMorse(text);

					System.out.println("Morse code: " + result);

				}
				case "2" -> {

					System.out.print("\nEnter Morse code: ");
					String morse = scanner.nextLine();

					String result = morseCode.convertToEnglish(morse);

					System.out.println("English text: " + result);

					// Exit the program
				}
				case "3" -> {

					running = false;
					System.out.println("\nThanks !");
				}
				default -> System.out.println("\nPlease choose 1, 2 or 3.");
			}
		}

		scanner.close();
	}
}