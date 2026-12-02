package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MorseCodeTest {

	MorseCode morseCode = new MorseCode();

	// Test 1: Convert one English letter to Morse code
	@Test
	public void testEnglishLetterToMorse() {

		String expected = ".-";
		String actual = morseCode.convertToMorse("A");

		assertEquals(expected, actual);
	}

	// Test 2: Convert one Morse code to English
	@Test
	public void testMorseToEnglishLetter() {

		String expected = "A";
		String actual = morseCode.convertToEnglish(".-");

		assertEquals(expected, actual);
	}

	// Test 3: Convert multiple English letters
	@Test
	public void testEnglishWordToMorse() {

		String expected = ".... . .---";
		String actual = morseCode.convertToMorse("HEJ");

		assertEquals(expected, actual);
	}

	// Test 4: Convert multiple Morse codes
	@Test
	public void testMorseToEnglishWord() {

		String expected = "HEJ";
		String actual = morseCode.convertToEnglish(".... . .---");

		assertEquals(expected, actual);
	}

	// Test 5: Convert English text with spaces
	@Test
	public void testEnglishTextWithSpaces() {

		String expected = ".... . .-.. .-.. --- .-- --- .-. .-.. -..";
		String actual = morseCode.convertToMorse("HELLO WORLD");

		assertEquals(expected, actual);
	}

	// Test 6: Check invalid English characters
	@Test
	public void testInvalidEnglishCharacter() {

		String expected = "Please use only letters A to Z";
		String actual = morseCode.convertToMorse("HELLO123");

		assertEquals(expected, actual);
	}

	// Test 7: Check invalid Morse code
	@Test
	public void testInvalidMorseCode() {

		String expected = "This Morse code is not valid";
		String actual = morseCode.convertToEnglish("......");

		assertEquals(expected, actual);
	}

	// Test 8: Check empty input
	@Test
	public void testEmptyInput() {

		String expected = "Please enter something";
		String actual = morseCode.convertToMorse("");

		assertEquals(expected, actual);
	}
}