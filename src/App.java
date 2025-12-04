import javax.swing.*;

public class App {


    public static void main(String[] args) {
        final int frameWidth = 800;
        final int frameHeight = 800;

        JFrame frame = new JFrame("Flappy Bird");
        frame.setSize(frameWidth, frameHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        FlappyBird flappyBird = new FlappyBird();







        frame.add(flappyBird);
        frame.pack();
        flappyBird.requestFocus();
        frame.setVisible(true);

    }
}
