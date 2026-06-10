package main;

import javax.swing.JFrame;

// the MAIN CLASS is where all issue pointers go
public class Main {
    // general rule 2D games will continually run and paint as the program goes on
    // it wont stop unless you close the game

    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Project Island 0.0.0.1");

        window.setLocationRelativeTo(null);

        GamePanel game_Panel = new GamePanel();
        window.add(game_Panel); // connects both

        window.pack(); // lets you see it

        game_Panel.requestFocusInWindow();
        
        game_Panel.setupGame();
        game_Panel.startGameThread();
        window.setVisible(true);
    }
}
