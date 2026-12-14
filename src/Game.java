
import java.util.Scanner;
import java.util.ArrayList;

public class Game {

    private Scanner input;
    private Player player;
    private boolean running;

    private ArrayList<Item> inventory = new ArrayList<>();
    private ArrayList<IslandLocation> locations = new ArrayList<>();
    private ArrayList<Character> characters = new ArrayList<>();

    private int missionsCompleted = 0;
    private int survivalPoints = 0;

    public Game() {
        input = new Scanner(System.in);
        running = true;

        inventory.add(new Item("Water", "Drinking water", 3));
        inventory.add(new Item("Rope", "Useful for climbing", 1));
        inventory.add(new Item("Food", "Emergency food supplies", 5));

        locations.add(new IslandLocation("Sunny Beach", "A peaceful starting area", 1));
        locations.add(new IslandLocation("Hidden Cave", "A dark cave with unknown dangers", 7));
        locations.add(new IslandLocation("Dense Jungle", "A forest filled with wildlife", 5));

        characters.add(new Survivor("Zoe", 10));
        characters.add(new IslandExplorer("Jordan", 8));
    }

    public void start() {
        Utils.printHeader("Welcome to Lost Shores");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    createPlayer();
                    break;
                case 2:
                    chooseGameMode();
                    break;
                case 3:
                    viewPlayer();
                    break;
                case 4:
                    runPlaceholderAction();
                    break;
                case 5:
                    exitGame();
                    break;
                case 6:
                    viewInventory();
                    break;
                case 7:
                    viewCharacters();
                    break;
                case 8:
                	viewProgress();
                	break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }

        input.close();
    }

    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Start Survival Mission");
        System.out.println("5. Exit");
        System.out.println("6. View Inventory");
        System.out.println("7. View Island Characters");
        System.out.println("8. View Survival Progress");
        System.out.println("===============================");
    }

    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);

        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
    }

    private void chooseGameMode() {
        if (player == null) {
            System.out.println("Create a player first before choosing a theme.");
            return;
        }

        System.out.println();
        System.out.println("Choose your theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");
        System.out.println("4. Survival Island");

        int choice = Utils.readInt(input, "Enter your theme choice: ");

        switch (choice) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            case 4:
                player.setGameMode(GameMode.SURVIVAL_ISLAND);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: "
                + player.getGameMode().getDisplayName());
    }

    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

    private void runPlaceholderAction() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        System.out.println("\n=== ISLAND SURVIVAL MISSION ===");
        System.out.println("1. Explore the beach");
        System.out.println("2. Search the jungle");
        System.out.println("3. Return to camp");

        int choice = Utils.readInt(input, "Choose your action: ");

        switch (choice) {
            case 1:
                survivalPoints += 10;
                missionsCompleted++;
                inventory.get(0).addQuantity(1);
                System.out.println("You found fresh water!");
                break;

            case 2:
                survivalPoints += 20;
                missionsCompleted++;
                inventory.get(2).addQuantity(2);
                System.out.println("You collected food in the jungle!");
                break;

            case 3:
                System.out.println("You returned safely to camp.");
                break;

            default:
                System.out.println("Invalid mission choice. Try again.");
                return;
        }

        System.out.println("Missions completed: " + missionsCompleted);
        System.out.println("Survival points: " + survivalPoints);
        viewInventory();
    }

    private void viewInventory() {
        System.out.println("\n=== YOUR INVENTORY ===");

        for (Item item : inventory) {
            System.out.println(item.getName()
                    + " - Quantity: " + item.getQuantity());
        }
    }

    private void viewCharacters() {
        System.out.println("\n=== ISLAND CHARACTERS ===");

        for (Character character : characters) {
            System.out.println(character.getSummary());
        }
    }

    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
    
    private void viewProgress() {
        System.out.println("\n=== SURVIVAL PROGRESS ===");
        System.out.println("Missions completed: " + missionsCompleted);
        System.out.println("Survival points: " + survivalPoints);
    }
    
}
