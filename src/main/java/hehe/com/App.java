package hehe.com;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

public class App {
    public static void main(String[] args) {
        try {
            // Inisialisasi terminal & screen
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
            Screen screen = terminalFactory.createScreen();
            screen.startScreen();

            // View dan Controller
            BWTheme theme = new BWTheme();
            GameView gameView = new GameView(screen, theme);
            GameController gameController = new GameController(gameView);

            // Jalankan game
            gameController.start();

            // Setelah game selesai, stop screen
            screen.stopScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
