public class CD extends Item {
    private String artist;
    private int numberOfTracks;

    public CD(String title, String artist, int tracks, int time) {
        super(title, time); // Pass data to parent constructor
        this.artist = artist;
        this.numberOfTracks = tracks;
    }

    @Override
    public void print() {
        System.out.print("CD: " + artist + " - ");
        super.print(); // Reuse parent print logic
        System.out.println("Tracks: " + numberOfTracks);
        System.out.println();
    }
}