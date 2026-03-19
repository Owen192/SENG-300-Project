package ca.ucalgary.seng300.games;

/**
 * Game State Enumeration
 * <p>
 *     Enum containing all game states. See Game SM Diagram to understand why these states
 *     exist.
 * </p>
 * @author Jonathan Hooi
 * @email jonathan.hooi@ucalgary.ca
 * @version 0.2, 03/19/2026
 * @implNote Game State enums are sourced from the Game SM Diagram from Project Iteration 1
 */
public enum GameState {
    //TurnSelect constants
    DetermineActivePlayer("TurnSelect; determining active player"),
    AwaitingMove("TurnSelect; awaiting move from active player"),
    ValidatingMove("TurnSelect; validating move received from active player"),
    ApplyMove("TurnSelect; applying move to game (state update)"),
    CheckEndConditions("TurnSelect; checking game end conditions"),
    GameTerminate("TurnSelect; Game termination");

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
