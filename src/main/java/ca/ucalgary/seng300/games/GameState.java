package ca.ucalgary.seng300.games;

/**
 * Game State Enumeration
 * <p>
 *     Enum containing all game states. See Game SM Diagram to understand why these states
 *     exist.
 * </p>
 * @author Jonathan Hooi
 * @email jonathan.hooi@ucalgary.ca
 * @version 0.3, 03/19/2026
 * @implNote Game State enums are sourced from the Game SM Diagram from Project Iteration 1
 */
public enum GameState {
    //TurnSelect constants
    DETERMINE_ACTIVE_PLAYER("TurnSelect; determining active player"),
    AWAITING_MOVE("TurnSelect; awaiting move from active player"),
    VALIDATING_MOVE("TurnSelect; validating move received from active player"),
    APPLY_MOVE("TurnSelect; applying move to game (state update)"),
    CHECK_END_CONDITIONS("TurnSelect; checking game end conditions"),
    GAME_TERMINATE("TurnSelect; Game termination"),

    //Player Game-Termination constants
    WIN("Player won terminated game"),
    DRAW("Players drew terminated game"),
    LOSE("Player lost terminated game");

    //Game-Result constants
    //TODO

    //Field variable to store description text of constants
    private String description;

    //Constant description Constructor
    private GameState(String description) {
        this.description = description;
    }

    //Getter method for constant description
    public String getDescription() {
        return description;
    }

}
