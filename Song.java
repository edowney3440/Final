/**
 * Project: Music Playlist Manager
 * Team: A'miya Tippett, Savion Tyler, Ethan Downey
 * Course: Data Structures
 * Date: April 30, 2026
 */

/**
 * Represents a song in the playlist
 * Stores title, artist, and duration
 */
public class Song extends Media {

    private String artist;
    private String duration;

    Song next;
    Song prev;

    /**
     * Creates a Song object
     * @param title the song title
     * @param artist the artist name
     * @param duration the length of the song
     */
    public Song(String title, String artist, String duration) {
        super(title);
        this.artist = artist;
        this.duration = duration;
        this.next = null;
        this.prev = null;
    }

    /**
     * Returns the title of the song
     * @return the song title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the artist of the song
     * @return the artist name
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Returns the duration of the song
     * @return the song duration in mm:ss form
     */
    public String getDuration() {
        return duration;
    }

    /**
     * Returns a formatted string of the song
     * @return title and artist
     */
    @Override
    public String toString() {
        return getTitle() + " - " + getArtist() + " (" + getDuration() + ")";
    }
}