// This class manages the game table and player interactions
// TODO: Refactor to separate UI logic from game logic
public class GameTable {

    // TODO: Add proper error handling for invalid table size
    public void createTable(int size) {
        if (size <= 0) {
            // TODO: Log the error and throw an exception
            System.out.println("Invalid table size");
            return;
        }
        System.out.println("Creating a game table of size: " + size);
    }

    // Adds a player to the game
    // TODO: Validate player details before adding
    public void addPlayer(String playerName) {
        if (playerName == null || playerName.isEmpty()) {
            // TODO: Log the error and handle invalid player names
            System.out.println("Invalid player name");
            return;
        }
        System.out.println("Player added: " + playerName);
    }
}