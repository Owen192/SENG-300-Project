package ca.ucalgary.seng300.core.leaderboard;

public class ScoreEntry {
    private String username;
    private int wins;
    private int matches;

    public void compareTo(ScoreEntry scoreEntry1, ScoreEntry scoreEntry2){
        // why compare inside scoreEntry?
    }

    public int getWins (){
        return this.wins;
    }

    public int getMatches (){
        return this.matches;
    }

    public String getUsername (ScoreEntry scoreEntry){
        return this.username;
    }

    // why need to store gameID?

}
