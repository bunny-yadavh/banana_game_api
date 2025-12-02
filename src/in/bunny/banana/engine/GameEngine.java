///*
//package in.bunny.banana.engine;
//
//import java.awt.image.BufferedImage;
//
//
//public class GameEngine {
//	String thePlayer = null;
//
//	
//	public GameEngine(String player) {
//		thePlayer = player;
//	}
//
//	int counter = 0;
//	int score = 0;
//	GameServer theGames = new GameServer();
//	Game current = null;
//
//	public BufferedImage nextGame() {
//		current = theGames.getRandomGame();
//		return current.getImage();
//
//	}
//
//	
//	public boolean checkSolution( int i) {
//		if (i == current.getSolution()) {
//			score++;
//			return true;
//		} else {
//			return false;
//		}
//	}
//
//	
//	public int getScore() {
//		return score;
//	}
//
//}
//*/
//
//
//
//package in.bunny.banana.engine;
//
//import java.awt.image.BufferedImage;
//
///**
// * Main class where the games are coming from.
// */
//public class GameEngine {
//    private String thePlayer; // Player name
//    private int counter = 0;
//    private int score = 0;
//    private GameServer theGames = new GameServer();
//    private Game current = null;
//
//    /**
//     * Each player has their own game engine.
//     * 
//     * @param player the player's name
//     */
//    public GameEngine(String player) {
//        this.thePlayer = player;
//    }
//
//    /**
//     * Returns the player's name.
//     */
//    public String getPlayerName() {
//        return thePlayer;
//    }
//
//    /**
//     * Retrieves a game. This basic version only has two games that alternate.
//     */
//    public BufferedImage nextGame() {
//        current = theGames.getRandomGame();
//        return current.getImage();
//    }
//
//    /**
//     * Checks if the parameter i is a solution to the game.
//     */
//    public boolean checkSolution(int i) {
//        if (i == current.getSolution()) {
//            score++;
//            return true;
//        } else {
//            return false;
//        }
//    }
//
//    /**
//     * Retrieves the score.
//     */
//    public int getScore() {
//        return score;
//    }
//
//    /**
//     * Resets score and counter for a new game.
//     */
//    public void resetGame() {
//        this.score = 0;
//        this.counter = 0;
//    }
//}


package in.bunny.banana.engine;

import java.awt.image.BufferedImage;

/**
 * Main class where the games are coming from.
 * Integrated with Session to store player progress.
 */
public class GameEngine {

    private String thePlayer; // Player name
    private int score = 0;
    private int correct = 0;
    private int wrong = 0;

    private GameServer theGames = new GameServer();
    private Game current = null;

    /**
     * Each player has their own game engine.
     * Stores player in Session.
     */
    public GameEngine(String player) {
        this.thePlayer = player;

        // Store player in session
        Session.setCurrentUser(player);

        // Reset session score
        Session.setCurrentScore(0);
        Session.setCorrectAnswers(0);
        Session.setWrongAnswers(0);
    }

    public String getPlayerName() {
        return thePlayer;
    }

    /**
     * Loads the next game.
     */
    public BufferedImage nextGame() {
        current = theGames.getRandomGame();
        return current.getImage();
    }

    /**
     * Checks the player's solution.
     * Updates Session automatically.
     */
    public boolean checkSolution(int answer) {
        if (answer == current.getSolution()) {
            score++;
            correct++;

            // Update Session
            Session.setCurrentScore(score);
            Session.setCorrectAnswers(correct);

            return true;
        } else {
            wrong++;

            Session.setWrongAnswers(wrong);

            return false;
        }
    }

    /**
     * Retrieves score (still needed by UI).
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets values for new game session.
     */
    public void resetGame() {
        score = 0;
        correct = 0;
        wrong = 0;

        Session.setCurrentScore(0);
        Session.setCorrectAnswers(0);
        Session.setWrongAnswers(0);
        Session.setTimeLeft(0);
    }
}
