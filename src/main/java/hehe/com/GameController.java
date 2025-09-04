package hehe.com;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameController {

	private final List<String> words = new CopyOnWriteArrayList<>();
	private int score = 0;
	private boolean stop = false;
	private final WordGenerator generator = new WordGenerator();
	private final GameView view;

	public GameController(GameView view) {
		this.view = view;
	}

	public void start() {
		int lengthWord = 3;
		long time = 1000 * 30; // misal 30 detik buat tes (bisa 60.000 utk 1 menit)

		generateWords(lengthWord);
		view.updateWords(words);
		view.updateScore(score);

		ExecutorService executor = Executors.newFixedThreadPool(3);

		// Timer
		executor.execute(() -> {
			try {
				Thread.sleep(time);
				stop = true;
				view.showGameOverScreen(score);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		});

		// Input dari user via GameView
		executor.execute(() -> {
			while (!stop) {
				String input = view.takeInput();
				if (!input.isEmpty()) {
					if (words.contains(input)) {
						words.remove(input);
						score++;
						view.updateScore(score);
					}
					if (words.isEmpty()) {
						generateWords(lengthWord);
					}
					view.updateWords(words);
				}
				try {
					Thread.sleep(100); // biar gak busy loop
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});

		// Update kata ke layar secara berkala
		executor.execute(() -> {
			while (!stop) {
				view.updateWords(words);
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});

		executor.shutdown();

		// Jalankan loop GUI
		view.start();
	}

	private void generateWords(int lengthWord) {
		for (int i = 0; i < 10; i++) {
			String word = generator.generateWord(lengthWord);
			words.add(word);
		}
	}
}
