package aims;

public class DigitalVideoDisc extends Disc implements Playable {
    
    public DigitalVideoDisc(int id, String title, String category, float cost, int length, String director) {
        super(id, title, category, cost, length, director);
    }

    public void play() {
        if (this.getLength() <= 0) {
            System.out.println("ERROR: DVD " + this.getTitle() + " cannot be played.");
            return;
        }
        System.out.println("Playing DVD: " + this.getTitle());
        System.out.println("DVD length: " + this.getLength() + " mins");
    }

    public String toString() {
        return "DVD - ID: " + getId() + " - " + getTitle() + " - " + getCategory() + " - Director: " + getDirector() + " - Length: " + getLength() + ": " + getCost() + " $";
    }
}