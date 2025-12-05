import javax.swing.*;

public class Play {

    public static void main(String[] args) {
        // frame width and height
        final int frameWidth = 800;
        final int frameHeight = 800;

        // create the frame and set size
        JFrame frame = new JFrame("Flappy Bird");
        frame.setSize(frameWidth, frameHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        // create the flappy bird object (label)
        FlappyBird flappyBird = new FlappyBird();

        // then add it to this frame 
        frame.add(flappyBird);
        frame.pack();
        flappyBird.requestFocus();
        frame.setVisible(true);

    }
}
