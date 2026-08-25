/**
 * Project: Music Playlist Manager
 * Team: A'miya Tippett, Savion Tyler, Ethan Downey
 * Course: Data Structures
 * Date: April 30, 2026
 */

/**
 * A doubly linked list that manages a playlist of songs
 * Adds, removes, and navigates songs
 */
public class DoublyLinkedList<T extends Song> implements Displayable {
    private T head;
    private T tail;
    private T currentSong;
    private int size;

    /**
     * Creates an empty playlist
     */
    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Starts playing from the first song
     */
    public void start() {
        currentSong = head;

        if (currentSong != null) {
            System.out.println("Now playing: " + currentSong.getTitle());
        } else {
            System.out.println("Playlist is empty");
        }
    }

    /**
     * Moves to the next song
     */
    public void next() {
        if (currentSong == null || currentSong.next == null) {
            System.out.println("No next song");
            return;
        }

        currentSong = (T) currentSong.next;
        System.out.println("Now playing: " + currentSong.getTitle());
    }

    /**
     * Moves to the previous song
     */
    public void previous() {
        if (currentSong == null || currentSong.prev == null) {
            System.out.println("No previous song");
            return;
        }

        currentSong = (T) currentSong.prev;
        System.out.println("Now playing: " + currentSong.getTitle());
    }

    /**
     * Adds a song to the front of the playlist
     */
    public void addToFront(String title, String artist, String duration) {
         T newSong = (T) new Song(title, artist, duration);

        if (head == null) {
            head = newSong;
            tail = newSong;
        } else {
            newSong.next = head;
            head.prev = newSong;
            head = newSong;
        }

        size++;
    }

    /**
     * Removes the first song in the playlist
     */
    public void removeFromFront() {
        if (head == null) {
            System.out.println("Playlist is empty");
            return;
        }

        head = (T) head.next;

        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }

        size--;
    }

    /**
     * Adds a song to the end of the playlist
     */
    public void addToBack(String title, String artist, String duration) {
        T newSong = (T) new Song(title, artist, duration);

        if (head == null) {
            head = newSong;
            tail = newSong;
        } else {
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }

        size++;
    }

    /**
     * Removes a song by its title
     * @param title the title of the song to remove
     */
    public void removeByTitle(String title) {
        if (head == null) {
            System.out.println("Playlist is empty");
            return;
        }

        T current = head;

        while (current != null) {
            if (current.getTitle().equals(title)) {

                // removing head
                if (current == head) {
                    removeFromFront();
                    return;
                }

                // removing tail
                if (current == tail) {
                    tail = (T) tail.prev;
                    tail.next = null;
                    size--;
                    return;
                }

                // removing middle node
                current.prev.next = current.next;
                current.next.prev = current.prev;
                size--;
                return;
            }

            current = (T) current.next;
        }

        System.out.println("Song not found");
    }

    /**
     * Removes a song at a given position
     * @param position the position in the playlist
     */
    public void removeAtPosition(int position) {
        if (head == null) {
            System.out.println("Playlist is empty");
            return;
        }

        if (position < 1 || position > size) {
            System.out.println("Invalid position");
            return;
        }

        // removing first node
        if (position == 1) {
            removeFromFront();
            return;
        }

        T current = head;

        for (int i = 1; i < position; i++) {
            current = (T) current.next;
        }

        // removing last node
        if (current == tail) {
            tail = (T) tail.prev;
            tail.next = null;
            size--;
            return;
        }

        // removing middle node
        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;
    }

    /**
     * Displays all songs in the playlist
     */
    public void display() {
        T current = head;
        int position = 1;

        while (current != null) {
            System.out.println(position + ". " + current.toString());
            current = (T) current.next;
            position++;
        }
    }
}