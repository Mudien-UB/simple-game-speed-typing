package hehe.com;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WordGeneratorTest {

	private WordGenerator generator;

	@BeforeEach
	void setUp() {
		generator = new WordGenerator();
	}

	@Test
	void testGenerateWord() {

		String word = generator.generateWord(3);
		System.out.println(word);

	}
}
