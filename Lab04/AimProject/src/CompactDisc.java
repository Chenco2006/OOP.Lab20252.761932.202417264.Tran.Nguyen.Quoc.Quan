package aims;
import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc(int id, String title, String category, float cost, String director, String artist) {
        super(id, title, category, cost, 0, director);
        this.artist = artist;
    }

    public String getArtist() { return artist; }

    public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
            System.out.println("Track '" + track.getTitle() + "' added successfully.");
        } else {
            System.out.println("Track '" + track.getTitle() + "' already exists in CD.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track '" + track.getTitle() + "' removed.");
        } else {
            System.out.println("Track '" + track.getTitle() + "' not found.");
        }
    }

    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    public void play() {
        if (this.getLength() <= 0) {
            System.out.println("ERROR: CD " + this.getTitle() + " cannot be played.");
            return;
        }
        System.out.println("Playing CD: " + this.getTitle() + " by " + artist);
        System.out.println("Total CD length: " + this.getLength() + " mins");
        for (Track track : tracks) {
            track.play();
        }
    }

    public String toString() {
        return "CD - ID: " + getId() + " - " + getTitle() + " - " + getCategory() + " - Artist: " + artist + " - Tracks: " + tracks.size() + " - Length: " + getLength() + ": " + getCost() + " $";
    }
}