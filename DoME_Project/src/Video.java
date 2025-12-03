public class Video extends Item {
    private String director;

    public Video(String title, String director, int time) {
        super(title, time);
        this.director = director;
    }

    @Override
    public void print() {
        System.out.print("VIDEO: Director " + director + " - ");
        super.print();
        System.out.println();
    }
}