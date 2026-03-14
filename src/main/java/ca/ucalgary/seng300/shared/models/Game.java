package ca.ucalgary.seng300.shared.models;

/**
 * Represents a game available on the platform.
 * This is a shared model class used across all sub-teams. Any changes
 * require cross-team review per the Integration Release Plan.
 */
public class Game {
    // TODO: Implement game model — placeholder for Platform Core / cross-team use

    private String id;

    /**
     * Returns the id of the game object, this class is not fully implemented but this function was
     * required for GameRegistry Class
     * @return the id of the game object
     */
    public String getID()
    {
        return id;
    }
}
