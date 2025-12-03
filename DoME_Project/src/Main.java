//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // TASK 1

    public static void main(String[] args) {
        Database db = new Database();

        // Creating objects
        CD cd1 = new CD("Thriller", "Michael Jackson", 9, 42);
        Video video1 = new Video("Inception", "Christopher Nolan", 148);

        // Adding to database
        db.addItem(cd1);
        db.addItem(video1);

        // Listing contents
        System.out.println("--- Task 1 Output ---");
        db.list();


        System.out.println("--- Task 2 Output ---");
        // 1. Create CD and add to DB
        CD cd2 = new CD("Back in Black", "AC/DC", 10, 42);
        db.addItem(cd2);

        // 2. List (Comment is empty)
        System.out.println("Before comment:");
        db.list();

        // 3. Add comment to the object reference OUTSIDE the db
        cd2.setComment("Greatest rock album ever.");

        // 4. List again
        System.out.println("After setting comment:");
        db.list();

        System.out.println("--- Task 3 Output ---");
        CD cd3 = new CD("25", "Adele", 11, 48);
        cd3.setComment("Beautiful voice"); // This is defined in Item, not CD
        cd3.setGotIt(true);
        // This is defined in Item, not CD

        System.out.println("--- Task 5 Output ---");
        db.searchByTitle("Thriller");

        db.removeByTitle("Inception");
        System.out.println("List after removal:");
        db.list();

    }
}