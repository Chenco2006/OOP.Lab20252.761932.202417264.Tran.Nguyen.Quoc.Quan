package aims;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() { return title; }
    public int getLength() { return length; }

    @Override
    public void play() {
        if (this.getLength() <= 0) {
            System.out.println("ERROR: Track " + this.getTitle() + " cannot be played (invalid length).");
            return;
        }
        System.out.println("Playing track: " + this.getTitle());
        System.out.println("Track length: " + this.getLength() + " mins");
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Track)) return false;
        Track other = (Track) obj;
        return this.title != null && this.title.equalsIgnoreCase(other.title) && this.length == other.length;
    }
}