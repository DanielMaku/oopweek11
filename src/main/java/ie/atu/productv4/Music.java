package ie.atu.productv4;

public class Music extends Product {

    private String artist;
    private String label;

    public Music() {
        super();
        artist = "";
        label = "";
        count++;
    }

    public void setArtist(String author) {
        this.artist = author;
    }

    public String getArtist() {
        return artist;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return super.toString() + " by " + artist + "\n" + label;
    }
}

