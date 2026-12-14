// Imports Scanner to accept keyboard input
import java.util.Scanner;

// Main class where program execution begins
public class Main {

    private static final String ACCOUNT_NAME = "Shreyas A";
    private static final String GMAIL = "shreyasananthamurthy@gmail.com";

    // Main method: entry point of Java program
    public static void main(String[] args) {

        // Creates Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Creates manager object
        LostAndFoundManager manager =
                new LostAndFoundManager();

        // Variable to store menu choice
        int choice;

        // do-while executes menu at least once
        do {

            // Displays application menu
            System.out.println("\n===== LOST AND FOUND SYSTEM =====");
            System.out.println("1. Report Lost Item");
            System.out.println("2. Report Found Item");
            System.out.println("3. View All Items");
            System.out.println("4. Search Item");
            System.out.println("5. Exit");

            // Accepts user's menu choice
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            // Consumes leftover newline character
            sc.nextLine();

            // Selects operation based on user choice
            switch (choice) {

                // Option 1: Report Lost Item
                case 1:

                    // Accepts lost item ID
                    System.out.print("Enter Item ID: ");
                    int lostId = sc.nextInt();
                    sc.nextLine();

                    // Accepts lost item name
                    System.out.print("Enter Item Name: ");
                    String lostName = sc.nextLine();

                    // Accepts lost item description
                    System.out.print("Enter Description: ");
                    String lostDesc = sc.nextLine();

                    // Creates LostItem object
                    // Passes object to manager for storage
                    manager.addItem(
                        new LostItem(lostId, lostName, lostDesc)
                    );

                    // Exits current switch case
                    break;

                // Option 2: Report Found Item
                case 2:

                    // Accepts found item ID
                    System.out.print("Enter Item ID: ");
                    int foundId = sc.nextInt();
                    sc.nextLine();

                    // Accepts found item name
                    System.out.print("Enter Item Name: ");
                    String foundName = sc.nextLine();

                    // Accepts found item description
                    System.out.print("Enter Description: ");
                    String foundDesc = sc.nextLine();

                    // Creates FoundItem object
                    // Adds object to ArrayList
                    manager.addItem(
                        new FoundItem(foundId, foundName, foundDesc)
                    );

                    // Exits current switch case
                    break;

                // Option 3: Display all items
                case 3:

                    // Calls method to display stored records
                    manager.displayAllItems();
                    break;

                // Option 4: Search for an item
                case 4:

                    // Accepts item name for searching
                    System.out.print("Enter item name to search: ");
                    String searchName = sc.nextLine();

                    // Calls search method
                    manager.searchItem(searchName);
                    break;

                // Option 5: Exit application
                case 5:

                    // Displays exit message
                    System.out.println("Thank you!");
                    break;

                // Executes when choice is invalid
                default:

                    // Displays invalid choice message
                    System.out.println("Invalid choice!");
            }

        // Repeats menu until user enters 5
        } while (choice != 5);

        // Closes Scanner resource
        sc.close();
    }
}