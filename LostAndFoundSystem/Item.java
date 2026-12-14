// Abstract parent class for all items
abstract class Item {

    // Private variables demonstrate Encapsulation
    private int id;
    private String name;
    private String description;

    // Constructor to initialize item details
    public Item(int id, String name, String description) {

        // 'this' refers to the current object
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // Getter method to access private ID
    public int getId() {
        return id;
    }

    // Getter method to access private name
    public String getName() {
        return name;
    }

    // Getter method to access private description
    public String getDescription() {
        return description;
    }

    // Abstract method implemented by child classes
    abstract void displayDetails();
}