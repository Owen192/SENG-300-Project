package ca.ucalgary.seng300;

import ca.ucalgary.seng300.core.registry.ChatRegistry;
import ca.ucalgary.seng300.core.registry.GameRegistry;
import ca.ucalgary.seng300.core.registry.PlayerRegistry;
import ca.ucalgary.seng300.shared.models.Game;
import ca.ucalgary.seng300.shared.models.Message;
import ca.ucalgary.seng300.shared.models.Player;
import ca.ucalgary.seng300.shared.models.Tag;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DatabaseTest {

    @BeforeEach
    void setUp() {
        ChatRegistry.getInstance().clearChat();
        PlayerRegistry.getInstance().clear();
        GameRegistry.getInstance().ListAll().clear();
    }

    // -----------------------------
    // ChatRegistry tests
    // -----------------------------

    @Test
    void testChatRegistrySingletonExists() {
        ChatRegistry registry = ChatRegistry.getInstance();
        assertNotNull(registry, "ChatRegistry instance should not be null.");
    }

    @Test
    void testChatRegistryAddMessage() {
        ChatRegistry registry = ChatRegistry.getInstance();

        Message msg = new Message("Hello", "Player 1");
        registry.addMessage(msg);

        assertEquals(1, registry.ListAll().size(), "ChatRegistry should contain one message.");
        assertEquals(msg, registry.ListAll().get(0), "Stored message should match added message.");
    }

    @Test
    void testChatRegistryStartsEmpty() {
        ChatRegistry registry = ChatRegistry.getInstance();

        assertTrue(registry.ListAll().isEmpty(), "ChatRegistry should start empty.");
    }

    @Test
    void testChatRegistryClearChat() {
        ChatRegistry registry = ChatRegistry.getInstance();

        registry.addMessage(new Message("Hi", "Player 1"));
        registry.addMessage(new Message("Hey", "Player 2"));

        assertEquals(2, registry.ListAll().size(), "ChatRegistry should contain two messages before clear.");

        registry.clearChat();

        assertTrue(registry.ListAll().isEmpty(), "ChatRegistry should be empty after clearChat().");
    }

    @Test
    void testChatRegistryMultipleMessagesCount() {
        ChatRegistry registry = ChatRegistry.getInstance();

        registry.addMessage(new Message("One", "Player 1"));
        registry.addMessage(new Message("Two", "Player 2"));
        registry.addMessage(new Message("Three", "Player 1"));

        assertEquals(3, registry.ListAll().size(), "ChatRegistry should report correct number of messages.");
    }

    // -----------------------------
    // PlayerRegistry tests
    // -----------------------------

    @Test
    void testPlayerRegistryRegisterPlayer() {
        PlayerRegistry registry = PlayerRegistry.getInstance();
        Player player = new Player("Shubhangi");

        registry.register(player);

        assertEquals(1, registry.listAll().size(), "PlayerRegistry should contain one player.");
        assertEquals(player, registry.listAll().get(0), "Stored player should match registered player.");
    }

    @Test
    void testPlayerRegistryFindByName() {
        PlayerRegistry registry = PlayerRegistry.getInstance();
        Player player = new Player("Shubhangi");

        registry.register(player);

        Player found = registry.findByName("Shubhangi");

        assertNotNull(found, "findByName should return a player when name exists.");
        assertEquals("Shubhangi", found.getName(), "Found player name should match search name.");
    }

    @Test
    void testPlayerRegistryFindByNameWhenItemDNE() {
        PlayerRegistry registry = PlayerRegistry.getInstance();

        Player found = registry.findByName("Unknown");

        assertNull(found, "findByName should return null when player does not exist.");
    }

    @Test
    void testPlayerRegistryUnregisterPlayer() {
        PlayerRegistry registry = PlayerRegistry.getInstance();
        Player player = new Player("Shubhangi");

        registry.register(player);
        assertEquals(1, registry.listAll().size(), "PlayerRegistry should contain player before unregister.");

        registry.unregister(player);

        assertTrue(registry.listAll().isEmpty(), "PlayerRegistry should be empty after unregister.");
    }

    @Test
    void testPlayerRegistryStartsEmpty() {
        PlayerRegistry registry = PlayerRegistry.getInstance();

        assertEquals(0, registry.listAll().size(), "PlayerRegistry should start empty.");
    }

    // -----------------------------
    // GameRegistry tests
    // -----------------------------

    @Test
    void testGameRegistryRegisterGame() {
        GameRegistry registry = GameRegistry.getInstance();

        List<Tag> tags = Arrays.asList(
                new Tag("Two Player", "Purple"),
                new Tag("Classic", "Green")
        );

        Game game = new Game("101", "TicTacToe", "A simple game", tags, "TTT");
        registry.register(game);

        assertEquals(1, registry.ListAll().size(), "GameRegistry should contain one game.");
        assertEquals(game, registry.ListAll().get(0), "Stored game should match registered game.");
    }

    @Test
    void testGameRegistryFindById() {
        GameRegistry registry = GameRegistry.getInstance();

        List<Tag> tags = Arrays.asList(new Tag("Strategy", "Red"));
        Game game = new Game("102", "Connect 4", "Connect four pieces", tags, "C4");

        registry.register(game);

        Game found = registry.findById("102");

        assertNotNull(found, "findById should return a game when id exists.");
        assertEquals("102", found.getId(), "Found game id should match search id.");
    }

    @Test
    void testGameRegistryFindByName() {
        GameRegistry registry = GameRegistry.getInstance();

        List<Tag> tags = Arrays.asList(new Tag("Strategy", "Red"));
        Game game = new Game("102", "Connect 4", "Connect four pieces", tags, "C4");

        registry.register(game);

        Game found = registry.findByName("Connect 4");

        assertNotNull(found, "findByName should return a game when name exists.");
        assertEquals("Connect 4", found.getTitle(), "Found game title should match search title.");
    }

    @Test
    void testGameRegistryFindByIdWhenItemDNE() {
        GameRegistry registry = GameRegistry.getInstance();

        Game found = registry.findById("999");

        assertNull(found, "findById should return null when game does not exist.");
    }

    @Test
    void testGameRegistryStartsEmpty() {
        GameRegistry registry = GameRegistry.getInstance();

        assertEquals(0, registry.ListAll().size(), "GameRegistry should start empty.");
    }
}