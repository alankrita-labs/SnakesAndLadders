package SnakesAndLadders;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SnakesAndLadders {
    
	static int player1 = 0;
    static int player2 = 0;
    static boolean player1turn = true;
    static Random rand = new Random();

    
    static JPanel[] cells = new JPanel[101]; // Index 1 to 100
    static JLabel p1Label;
    static JLabel p2Label;
    static JButton rollButton;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snakes and Ladders");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setLayout(new BorderLayout());

        // zig-zag layout (boustrophedon)
        JPanel gridPanel = new JPanel(new GridLayout(10, 10));
        for (int row = 0; row < 10; row++) {
            int currentBoardRow = 10 - row; 
            boolean leftToRight = (currentBoardRow % 2 != 0);

            for (int col = 0; col < 10; col++) {
                int spaceNumber = leftToRight ? 
                    ((currentBoardRow - 1) * 10) + col + 1 : 
                    ((currentBoardRow - 1) * 10) + (10 - col);

                
                JPanel cell = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 2));
                cell.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                cell.add(new JLabel(String.valueOf(spaceNumber)));

                cells[spaceNumber] = cell;
                gridPanel.add(cell);
            }
        }


        
        p1Label = new JLabel(" P1 ");
        p1Label.setOpaque(true);
        p1Label.setBackground(Color.RED);
        p1Label.setForeground(Color.WHITE);

        p2Label = new JLabel(" P2 ");
        p2Label.setOpaque(true);
        p2Label.setBackground(Color.BLUE);
        p2Label.setForeground(Color.WHITE);

      
        cells[1].add(p1Label);
        cells[1].add(p2Label);
        player1 = 1;
        player2 = 1;


        rollButton = new JButton("Roll Dice (Player 1's Turn)");
        rollButton.setFont(new Font("Arial", Font.BOLD, 14));

        rollButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int diceroll = rand.nextInt(6) + 1;

                
                if (player1turn) {
                    player1 = game(diceroll, player1);
                    System.out.println("Player 1 rolled a " + diceroll + " | Current position: " + player1);
                    
                    
                    
                    jumpToken(p1Label, player1);
                    
                    player1turn = false;
                    rollButton.setText("Roll Dice (Player 2's Turn)");
                } else {
                    player2 = game(diceroll, player2);
                    System.out.println("Player 2 rolled a " + diceroll + " | Current position: " + player2);
                    
                    
                    // Instantly teleport P2's label to the updated position
                    jumpToken(p2Label, player2);
                    
                    player1turn = true;
                    rollButton.setText("Roll Dice (Player 1's Turn)");
                }

                
                if (player1 == 100) {
                    System.out.println("🎉 Player 1 won the game!");
                    rollButton.setEnabled(false);
                    rollButton.setText("Player 1 Won!");
                } else if (player2 == 100) {
                	System.out.println("🎉 Player 2 won the game!");
                    rollButton.setEnabled(false);
                    rollButton.setText("Player 2 Won!");
                }
            }
        });

        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(rollButton, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    
    private static void jumpToken(JLabel label, int targetSquare) {
        if (targetSquare >= 1 && targetSquare <= 100) {
            Component oldParent = label.getParent(); 
            cells[targetSquare].add(label);
            cells[targetSquare].revalidate();
            cells[targetSquare].repaint();

            if (oldParent != null) {
                oldParent.revalidate();
                oldParent.repaint();
            }
        }
    }


    
    public static int game(int diceroll, int position) {       
        if (position + diceroll > 100) {
            return position; 
        }
        
        position += diceroll;

        // Ladders
        if (position == 1) position = 38;
        else if (position == 4) position = 14;
        else if (position == 9) position = 31;
        else if (position == 21) position = 42;
        else if (position == 28) position = 84;
        else if (position == 36) position = 44;
        else if (position == 51) position = 67;
        else if (position == 71) position = 91;
        else if (position == 80) position = 100;
        // Snakes
        else if (position == 16) position = 6;
        else if (position == 47) position = 26;
        else if (position == 49) position = 11;
        else if (position == 56) position = 53;
        else if (position == 62) position = 19;
        else if (position == 64) position = 60;
        else if (position == 87) position = 24;
        else if (position == 93) position = 73;
        else if (position == 95) position = 75;
        else if (position == 98) position = 78;
        
        return position;
    }
}
