import javax.swing.*;
import java.awt.*;
import java.io.File;

public class GameLauncher {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Game Launcher");
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JButton b1 = new JButton("Flappy Bird");
        JButton b2 = new JButton("Pac-Man");
        JButton b3 = new JButton("Snake");

        b1.addActionListener(e -> launch("FLAPPYBIRD",  "App"));
        b2.addActionListener(e -> launch("PACMAN1",     "App"));
        b3.addActionListener(e -> launch("SNAKE GAME1", "SnakeGame"));

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);

        frame.add(panel);
        frame.setVisible(true);
    }

    static void launch(String folder, String mainClass) {
        try {
            File dir = new File(folder);
            new ProcessBuilder("cmd", "/c", "javac *.java && java " + mainClass)
                .directory(dir)
                .inheritIO()
                .start();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
