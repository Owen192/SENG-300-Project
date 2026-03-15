package ca.ucalgary.seng300.core.leaderboard;

import java.util.HashMap;

public class LeaderboardClient {
    private int currentUserID; // why is it String for ID in the first place?
    private String currentUsername;
    private boolean isLoggedIn;

    public void updateTotalWin(){
        // send score to database
        if (isLoggedIn){

        }

    }

    /*
    return the score of an entry?
     */
    public int requestTopScore(ScoreEntry scoreEntry){
        // request database
        if (isLoggedIn){

        }

        return 0;
    }

    /*
    return the userID of an entry?
     */
    public int requestUserTopScore(ScoreEntry scoreEntry){
        if (isLoggedIn){

        }
        return 0;
    }

    public HashMap<Integer, ScoreEntry> requestLeaderboard(){
        // request Leaderboard
        if (isLoggedIn){

        }
        return null;
    }
}
