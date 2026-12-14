// FoundItem inherits from the Item parent class
class FoundItem extends Item {

    // Constructor to initialize found item
    public FoundItem(int id, String name, String description) {

        // Passes values to parent class constructor
        super(id, name, description);
    }

    // Overrides the displayDetails method
    @Override
    void displayDetails() {

        // Displays found item heading
        System.out.println("\n--- FOUND ITEM ---");

        // Displays item ID
        System.out.println("ID: " + getId());

        // Displays item name
        System.out.println("Name: " + getName());

        // Displays item description
        System.out.println("Description: " + getDescription());
    }
}