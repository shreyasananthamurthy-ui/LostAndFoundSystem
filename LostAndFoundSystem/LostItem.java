// LostItem inherits properties from Item
class LostItem extends Item {

    // Constructor of LostItem
    public LostItem(int id, String name, String description) {

        // Calls the parent class constructor
        super(id, name, description);
    }

    // Overrides the parent class method
    @Override
    void displayDetails() {

        // Displays lost item information
        System.out.println("\n--- LOST ITEM ---");

        // Gets and displays item ID
        System.out.println("ID: " + getId());

        // Gets and displays item name
        System.out.println("Name: " + getName());

        // Gets and displays item description
        System.out.println("Description: " + getDescription());
    }
}