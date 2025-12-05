import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

public class FlappyBird extends JLabel implements ActionListener, KeyListener {
    JLabel label;
    // label width and height
    int labelWidth = 800;
    int labelHeight = 800;

    // Images
    Image backgroundImg;
    Image topPipeImg;
    Image bottomPipeImg;
    Image birdImg;
    Image cryingEmojiImg;

    // Bird (size of the bird and its location)
    int birdX = labelWidth / 8; // place the bird at 1/8 th of the label width from the left frame
    int birdY = labelHeight / 2; // puts the bird at half of the label (the screen)
    int birdWidth = 50;
    int birdHeight = 50;

    // inner class to access location, size and image of the bird
    class Bird {
        int x = birdX;
        int y = birdY;
        int width = birdWidth;
        int height = birdHeight;
        Image img;

        Bird(Image img) {
            this.img = img;
        }
    }

    // Pipes (size and loction)
    int pipeX = labelWidth;
    int pipeY = 0;
    int pipeWidth = 64;
    int pipeHeight = 512;

    // inner class to access location, size and image of the pipes
    class Pipe {
        int x = pipeX;
        int y = pipeY;
        int width = pipeWidth;
        int height = pipeHeight;
        Image img;
        boolean passed = false; // to keep track of the score

        Pipe(Image img) {
            this.img = img;
        }
    }

    // game logic
    Bird bird;
    double velocityX = -4; // move the pipes to the left speed (which simulates the bird moving right)
    double velocityY = 0; // move bird up/down (speed) ...speed starts from 0 and updates in the move()
                          // function
    double gravity = 0.5;

    ArrayList<Pipe> pipes;
    Random random = new Random();

    // timer for the game loop
    Timer gameLoop;
    // timer to place the pipes
    Timer placePipesTimer;

    // game over and score to keep track of the game status
    boolean gameOver = false;
    double score = 0;
    int openingSpace = labelHeight / 4; // the space between the top and bottom pipe

    // checks the score and updates the level to increase difficulty
    class Level {
        int value = 0;

        void currentScore(double score) {
            // check score and reduce the open space
            if (score >= 3) {
                value = 1;
                openingSpace = labelHeight / 5;
            }
            if (score >= 6) {
                value = 2;
                openingSpace = labelHeight / 6;
            }
            if (score >= 9) {
                value = 3;
                openingSpace = labelHeight / 7;
            }
            if (score >= 12) {
                value = 4;
                openingSpace = labelHeight / 8;
            }
            if (score >= 15) {
                value = 5;
                openingSpace = labelHeight / 9;
            }
            if (score >= 20) {
                value = 6;
                openingSpace = labelHeight / 10;
            }
        }

    }

    // contructor for FlappyBird
    FlappyBird() {
        setPreferredSize(new Dimension(labelWidth, labelHeight));

        setFocusable(true);
        addKeyListener(this);

        // load the images from the folder that this class is in
        backgroundImg = new ImageIcon(getClass().getResource("./background.png")).getImage();
        topPipeImg = new ImageIcon(getClass().getResource("./top_pipe.png")).getImage();
        bottomPipeImg = new ImageIcon(getClass().getResource("./bottom_pipe.png")).getImage();
        birdImg = new ImageIcon(getClass().getResource("./Flappy_bird.png")).getImage();
        cryingEmojiImg = new ImageIcon(getClass().getResource("./crying_emoji.png")).getImage();

        // create a new bird obj and pass it the bird image
        bird = new Bird(birdImg);
        // array list to store the pipe objects
        pipes = new ArrayList<Pipe>();

        // place pipes timer
        placePipesTimer = new Timer(1500, new ActionListener() { //
            @Override
            public void actionPerformed(ActionEvent e) { // place pipes every 1.5 sec
                placePipes();
            }
        }); // every 1.5 Seconds, we call placePipes() -> they are 1.5 sec appart

        // start placing the pipes
        placePipesTimer.start();

        // game loop
        gameLoop = new Timer(1000 / 60, this); // 1000/60 means 60 frame rate persecond (1000 miliseconds or 1 second
                                               // divided by 60)
        gameLoop.start(); // start the game loop
    }

    // place pipes
    public void placePipes() {
        int randomPipeY = (int) (pipeY - pipeHeight / 5 - Math.random() * (pipeHeight / 4)); // move every pipe by 1/5
                                                                                             // of its own value minus
                                                                                             // some random number
                                                                                             // between (0-1) multiplied
                                                                                             // by quarter the length of
                                                                                             // the pipe height and cast
                                                                                             // it to int

        // create a top pipe object and pass in the top pipe image
        Pipe topPipe = new Pipe(topPipeImg);
        topPipe.y = randomPipeY; // shift the pipe by random amount
        pipes.add(topPipe);

        // create a bottom pipe object and pass in the bottom pipe image
        Pipe bottomPipe = new Pipe(bottomPipeImg);
        bottomPipe.y = topPipe.y + pipeHeight + openingSpace;
        pipes.add(bottomPipe);
    }

    // draws graphics contents to the frame
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        // System.out.println("draw");

        // draws images to the size of the labels
        g.drawImage(backgroundImg, 0, 0, labelWidth, labelHeight, null);

        // draws the bird image to the size of the bird dimesions
        g.drawImage(bird.img, bird.x, bird.y, bird.width, bird.height, null);

        // draw the pipes using a loop
        for (int i = 0; i < pipes.size(); i++) {
            Pipe pipe = pipes.get(i); // get the pipe from the arraylist and draw it on the screen
            g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
        }

        // score
        g.setColor(Color.BLACK); // set the text color to black
        g.setFont(new Font("Arial", Font.BOLD, 70)); // set font and size

        // level display
        Level level = new Level();
        level.currentScore(score);

        // if the game is over display the score and crying emoji
        // else print (show the score) at the corner of the screen
        if (gameOver) {
            g.drawString("Game Over", 220, 350);
            g.drawString("Score: " + String.valueOf((int) score), 270, 440);
            g.drawImage(cryingEmojiImg, 310, 170, 180, 100, null);
            g.drawString("----------------", 220, 390);
            g.drawString("Level: " + level.value, 270, 510);

        } else {
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Score: " + String.valueOf((int) score), 10, 40);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Level: " + level.value, 670, 40);
        }
    }

    public void move() {
        // bird
        velocityY += gravity; // update the velocity with gravity (keeps the bird flying)
        bird.y += velocityY; // makes the bird not to fall
        bird.y = Math.max(bird.y, 0); // the max point the bird can go is up to y = 0

        // move the pipes
        for (int i = 0; i < pipes.size(); i++) {
            Pipe pipe = pipes.get(i); // get a pipe from the list
            pipe.x += velocityX; // update the position of the pipe by velocityX each frame

            if (!pipe.passed && bird.x > pipe.x + pipe.width) { // if the bird's x location is beyond the pipe's
                                                                // (including its width), and pipe.passed is false
                                                                // ->which gives us false and negating that would give
                                                                // us true which makes the if statement excute
                pipe.passed = true;
                score += 0.5; // give a score of 0.5 point for each pipe (top and bottom)
            }

            // check if there is a collision between the bird and the pipes and then game
            // over
            if (collision(bird, pipe)) {
                gameOver = true;
            }
        }

        // if the bird falls off the screen it is game over
        if (bird.y > labelHeight) {
            gameOver = true;
        }
    }

    // based on the location of the bird and the pipes, we determine if collision
    // has happened
    public boolean collision(Bird b, Pipe p) {
        return b.x < p.x + p.width && // b's top left corner doesn't reach p's top right corner
                b.x + b.width > p.x && // b's top right corner passes p's top left corner
                b.y < p.y + p.height && // b's top left corner doesn't reach p's bottom left corner
                b.y + b.height > p.y; // b's bottom left corner passes p's top left corner
    }

    // action listner -> when an action is performed it starts move() and repaint
    // function
    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint(); // repaints the component
        // stop the timer and gameLoop if the game is over
        if (gameOver) {
            placePipesTimer.stop();
            gameLoop.stop();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        // if the user pressed the space key, it gives the bird a velocity (changes it
        // from 0 or even going down to going up)
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            velocityY = -5; // go up by this amount of pixel every time the user hits space key
            // restart the game by resetting the variables
            if (gameOver) {
                bird.y = birdY;
                velocityY = 0;
                pipes.clear();
                score = 0;
                gameOver = false;
                gameLoop.start();
                placePipesTimer.start();
                openingSpace = labelHeight / 4;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

}