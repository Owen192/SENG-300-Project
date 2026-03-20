package ca.ucalgary.seng300.games;

/**
 * Player Class
 * <p>
 *     Class containing core player data modification/admin. Player stats and settings are
 *     handled by their respective helper classes.
 * </p>
 * @author Jonathan Hooi
 * @email jonathan.hooi@ucalgary.ca
 * @version 0.1, 03/19/2026
 * @implNote Construction of this Class made with respect to Player Profiles Stats Persistence
 * Diagram from Project Iteration 1
 */
public class Player {
    //TODO: figure out if deviation from diagram preferable; currently all String fields
    private String playerID;
    private String username;
    private String email;
    private String password;    //This seems asinine- unsafe.
    private String ranking;

    //TODO: rest of player class
}
