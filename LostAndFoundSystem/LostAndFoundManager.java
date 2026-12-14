// Imports ArrayList from Java utility package
import java.util.ArrayList;

// Class responsible for managing item records
class LostAndFoundManager {

    // ArrayList stores multiple Item objects
    // Private keyword demonstrates Encapsulation
    private ArrayList<Item> items = new ArrayList<>();

    // Method to add a new item
    public void addItem(Item item) {

        // Adds the item object to ArrayList
        items.add(item);

        // Displays confirmation message
        System.out.println("Item added successfully!");
    }

    // Method to display all stored items
    public void displayAllItems() {

        // Checks whether the ArrayList is empty
        if (items.isEmpty()) {

            // Displays message if no items exist
            System.out.println("No items available.");

            // Exits the method
            return;
        }

        // Enhanced for loop visits every item
        for (Item item : items) {

            // Calls the overridden method
            // Demonstrates Runtime Polymorphism
            item.displayDetails();
        }
    }

    // Method to search an item by name
    public void searchItem(String name) {

        // Initially assumes item is not found
        boolean found = false;

        // Loops through all stored items
        for (Item item : items) {

            // Compares item names without case sensitivity
            if (item.getName().equalsIgnoreCase(name)) {

                // Displays matching item details
                item.displayDetails();

                // Updates found status
                found = true;
            }
        }

        // Checks whether no matching item exists
        if (!found) {

            // Displays item not found message
            System.out.println("Item not found.");
        }
    }
}