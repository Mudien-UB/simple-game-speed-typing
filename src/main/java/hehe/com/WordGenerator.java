package hehe.com;

import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class WordGenerator {

	private final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
	private final Random random = new Random();

	public String generateWord(int length) {
		String word = IntStream.range(0, length).mapToObj(i -> String.valueOf(ALPHABET.charAt(random.nextInt(ALPHABET.length())))).collect(Collectors.joining());
		return word;
	}

}
