import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessGame extends JFrame implements ActionListener {

    JTextField guessField;
    JButton guessButton, resetButton;
    JLabel messageLabel, attemptsLabel;

    int randomNumber;
    int attempts;

    NumberGuessGame() {

        setTitle("Number Guessing Game");
        setSize(350,200);
        setLayout(new FlowLayout());

        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attempts = 0;

        add(new JLabel("Guess a number (1-100):"));

        guessField = new JTextField(10);
        add(guessField);

        guessButton = new JButton("Guess");
        resetButton = new JButton("Reset");

        add(guessButton);
        add(resetButton);

        messageLabel = new JLabel("Start guessing!");
        attemptsLabel = new JLabel("Attempts: 0");

        add(messageLabel);
        add(attemptsLabel);

        guessButton.addActionListener(this);
        resetButton.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == guessButton) {

            int guess = Integer.parseInt(guessField.getText());
            attempts++;

            if(guess < randomNumber) {
                messageLabel.setText("Too Low!");
            }
            else if(guess > randomNumber) {
                messageLabel.setText("Too High!");
            }
            else {
                messageLabel.setText("Correct! You guessed it.");
            }

            attemptsLabel.setText("Attempts: " + attempts);
        }

        if(e.getSource() == resetButton) {

            Random rand = new Random();
            randomNumber = rand.nextInt(100) + 1;
            attempts = 0;

            messageLabel.setText("Game Reset! Start guessing.");
            attemptsLabel.setText("Attempts: 0");
            guessField.setText("");
        }
    }

    public static void main(String[] args) {

        new NumberGuessGame();
    }
}