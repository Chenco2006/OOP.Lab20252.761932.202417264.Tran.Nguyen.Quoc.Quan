package aims;

public class DVDs {
    private String name;
    private String genre;
    private String director;
    private int duration;
    private float price;

    public DVDs(String name, String genre, String director, int duration, float price) {
        this.name = name;
        this.genre = genre;
        this.director = director;
        this.duration = duration;
        this.price = price;
    }

    public String getTitle() {
        return name;
    }

    public String getCategory() {
        return genre;
    }

    public String getDirector() {
        return director;
    }

    public int getDuration() {
        return duration;
    }

    public float getPrice() {
        return price;
    }
}