public class Item {
    private String title;
    private int playingTime;
    private boolean gotIt;
    private String comment;

    public Item(String title, int playingTime) {
        this.title = title;
        this.playingTime = playingTime;
        this.gotIt = false;
        this.comment = "";
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setGotIt(boolean gotIt) {
        this.gotIt = gotIt;
    }

    public String getTitle() {
        return title;
    }

    public String getComment() {
        return comment;
    }

    // This method will be printed by all children
    public void print() {
        System.out.print("Title: " + title + " (" + playingTime + " mins)");
        if (gotIt) System.out.print("*");
        System.out.println("\nComment: " + comment);
    }
}