package murach.business;

import java.io.Serializable;

public class Product implements Serializable {
    private String code;
    private String description;
    private String artist;
    private String mp3Url;

    public Product() {
    }

    public Product(String code, String description, String artist, String mp3Url) {
        this.code = code;
        this.description = description;
        this.artist = artist;
        this.mp3Url = mp3Url;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }
    public String getArtist() { return artist; }
    public String getMp3Url() { return mp3Url; }
}
