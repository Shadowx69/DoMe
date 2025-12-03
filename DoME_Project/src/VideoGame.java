public class VideoGame extends Item {

    //TASK 4


    private String platform;
    private int numberOfPlayers;

    public VideoGame(String title, String platform, int players, int time) {
        super(title, time);
        this.platform = platform;
        this.numberOfPlayers = players;
    }

    @Override
    public void print() {
        System.out.print("GAME (" + platform + "): ");
        super.print();
        System.out.println("Players: " + numberOfPlayers);
        System.out.println();
    }
}