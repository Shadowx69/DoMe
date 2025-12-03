import java.util.ArrayList;

public class Database {
    private ArrayList<Item> items;

    public Database() {
        items = new ArrayList<>();
    }

    public void addItem(Item theItem) {
        items.add(theItem);
    }

    public void list() {
        for (Item item : items) {
            item.print(); // Polymorphism: calls the correct print() for CD or Video
        }
    }

    // For Task 5
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public void removeByTitle(String title) {
        // Using removeIf (Java 8+) for clean code
        items.removeIf(item -> item.getTitle().equalsIgnoreCase(title));
        System.out.println("Removed items with title: " + title);
    }
    public void searchByTitle(String title) {
        System.out.println("Searching for: " + title);
        for (Item item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                item.print();
            }
        }
    }
}