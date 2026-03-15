package ca.ucalgary.seng300.core.leaderboard;

import java.util.HashMap;

public class LeaderboardDatabase {
    private HashMap<Integer, Integer> scoreDatabase;

    public boolean createUserScore(int currentUserID, ScoreEntry newScoreEntry){
        return false;
    }

    public boolean changeUserScore(int currentUserID, ScoreEntry newScoreEntry){
        // why originally return an int here


        return false;
    }

    public boolean resetScore(){
        // why return an int here in the class diagram
        return false;
    }
}
