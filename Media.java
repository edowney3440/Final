/**
 * Project: Music Playlist Manager
 * Team: A'miya Tippett, Savion Tyler, Ethan Downey
 * Course: Data Structures
 * Date: April 30, 2026
 */

/**
 * Base class for media objects
 * Stores shared data like title
 */
public class Media {
    protected String title;

    /**
     * Creates a Media object with a title
     * @param title the title of the media
     */
    public Media(String title) {
        this.title = title;
    }
}