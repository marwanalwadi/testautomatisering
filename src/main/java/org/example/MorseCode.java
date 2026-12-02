package org.example;
import java.util.HashMap;

public class MorseCode {
	private final HashMap<String, String> englishToMorse;
	private final HashMap<String, String> morseToEnglish;

	public MorseCode() {

		englishToMorse = new HashMap<>();
		morseToEnglish = new HashMap<>();

		// English letters to Morse code
		englishToMorse.put("A", ".-");
		englishToMorse.put("B", "-...");
		englishToMorse.put("C", "-.-.");
		englishToMorse.put("D", "-..");
		englishToMorse.put("E", ".");
		englishToMorse.put("F", "..-.");
		englishToMorse.put("G", "--.");
		englishToMorse.put("H", "....");
		englishToMorse.put("I", "..");
		englishToMorse.put("J", ".---");
		englishToMorse.put("K", "-.-");
		englishToMorse.put("L", ".-..");
		englishToMorse.put("M", "--");
		englishToMorse.put("N", "-.");
		englishToMorse.put("O", "---");
		englishToMorse.put("P", ".--.");
		englishToMorse.put("Q", "--.-");
		englishToMorse.put("R", ".-.");
		englishToMorse.put("S", "...");
		englishToMorse.put("T", "-");
		englishToMorse.put("U", "..-");
		englishToMorse.put("V", "...-");
		englishToMorse.put("W", ".--");
		englishToMorse.put("X", "-..-");
		englishToMorse.put("Y", "-.--");
		englishToMorse.put("Z", "--..");

		// Morse code to English letters
		morseToEnglish.put(".-", "A");
		morseToEnglish.put("-...", "B");
		morseToEnglish.put("-.-.", "C");
		morseToEnglish.put("-..", "D");
		morseToEnglish.put(".", "E");
		morseToEnglish.put("..-.", "F");
		morseToEnglish.put("--.", "G");
		morseToEnglish.put("....", "H");
		morseToEnglish.put("..", "I");
		morseToEnglish.put(".---", "J");
		morseToEnglish.put("-.-", "K");
		morseToEnglish.put(".-..", "L");
		morseToEnglish.put("--", "M");
		morseToEnglish.put("-.", "N");
		morseToEnglish.put("---", "O");
		morseToEnglish.put(".--.", "P");
		morseToEnglish.put("--.-", "Q");
		morseToEnglish.put(".-.", "R");
		morseToEnglish.put("...", "S");
		morseToEnglish.put("-", "T");
		morseToEnglish.put("..-", "U");
		morseToEnglish.put("...-", "V");
		morseToEnglish.put(".--", "W");
		morseToEnglish.put("-..-", "X");
		morseToEnglish.put("-.--", "Y");
		morseToEnglish.put("--..", "Z");
	}


	public String convertToMorse(String text) {

		text = text.trim();
		if (text.isEmpty()) {
			return "Please enter something";
		}
		text = text.toUpperCase();
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < text.length(); i++) {

			String letter = String.valueOf(text.charAt(i));

			if (!letter.equals(" ")) {
				String code = englishToMorse.get(letter);

				// Check if the letter is valid
				if (code == null) {
					return "Please use only letters A to Z";
				}
				result.append(code).append(" ");
			}
		}
		return result.toString().trim();
	}


	public String convertToEnglish(String morse) {

		morse = morse.trim();

		if (morse.isEmpty()) {
			return "Please enter something";
		}

		StringBuilder result = new StringBuilder();

		String[] codes = morse.split(" ");

		for (int i = 0; i < codes.length; i++) {

			if (!codes[i].isEmpty()) {

				String letter = morseToEnglish.get(codes[i]);
				if (letter == null) {
					return "This Morse code is not valid";
				}

				result.append(letter);
			}
		}
		return result.toString();
	}
}