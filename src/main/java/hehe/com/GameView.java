package hehe.com;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.Theme;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class GameView {
	private final MultiWindowTextGUI gui;
	private final Panel panel;
	private final Label scoreLabel;
	private final Label wordsLabel;
	private final TextBox inputBox;
	private final BlockingQueue<String> inputQueue = new LinkedBlockingQueue<>();
	private final BasicWindow window;
	private final Theme theme;

	public GameView(Screen screen, Theme theme) {
		this.gui = new MultiWindowTextGUI(
				screen,
				new DefaultWindowManager(),
				new EmptySpace(TextColor.ANSI.BLACK)
		);

		this.panel = new Panel(new LinearLayout(Direction.VERTICAL));

		scoreLabel = new Label("Skor: 0");
		wordsLabel = new Label("Kata: -");
		inputBox = new TextBox(new TerminalSize(20, 1));

		// listener input
		inputBox.setInputFilter((interactable, keyStroke) -> {
			if (keyStroke.getKeyType() == KeyType.Enter) {
				inputQueue.add(inputBox.getText().trim());
				inputBox.setText("");
				return false;
			}
			return true;
		});

		panel.addComponent(scoreLabel);
		panel.addComponent(wordsLabel);
		panel.addComponent(new Label("Ketik kata lalu tekan ENTER:"));
		panel.addComponent(inputBox);

		this.theme = theme;
		panel.setTheme(theme);
		inputBox.setTheme(theme);
		scoreLabel.setTheme(theme);
		wordsLabel.setTheme(theme);

		window = new BasicWindow("Typing Speed Game");
		window.setComponent(panel);

		// 🔹 Set ukuran lebih besar (contoh 50x20)
		window.setFixedSize(new TerminalSize(50, 20));

		// 🔹 Posisi di tengah
		window.setHints(Arrays.asList(Window.Hint.CENTERED));
	}

	public void updateWords(List<String> words) {
		wordsLabel.setText("Kata: " + String.join(", ", words));
	}

	public void updateScore(int score) {
		scoreLabel.setText("Skor: " + score);
	}

	public String takeInput() {
		String input = inputQueue.poll();
		return input == null ? "" : input;
	}

	// ❌ jangan dipakai lagi
	@Deprecated
	public void showGameOver(int score) {
		panel.addComponent(new Label("⏰ Game Over! Skor akhir: " + score));
	}

	// ✅ cara baru -> ganti layar
	public void showGameOverScreen(int score) {
		panel.removeAllComponents();

		Panel gameOverPanel = new Panel(new LinearLayout(Direction.VERTICAL));

		gameOverPanel.addComponent(new Label("⏰ Waktu habis!"));
		gameOverPanel.addComponent(new Label("Skor akhir kamu: " + score));

		panel.addComponent(gameOverPanel);
		window.setComponent(panel);
	}


	public void start() {
		gui.addWindowAndWait(window);
	}
}
