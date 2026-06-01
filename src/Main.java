import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        int borderWidth = 600;
        int borderHeight = 700;

        JFrame frame = new JFrame("Snake");
        frame.setSize(borderWidth,borderHeight);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        SnakeGame snakeGame = new SnakeGame(borderWidth,borderHeight);
        frame.add(snakeGame);
        frame.pack();
        snakeGame.requestFocus();
    }
}