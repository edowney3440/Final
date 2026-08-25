/**
 * Project: Music Playlist Manager
 * Team: A'miya Tippett, Savion Tyler, Ethan Downey
 * Course: Data Structures
 * Date: April 30, 2026
 */


import java.util.Scanner;

/**
 * Main class that runs the playlist program
 * Provides a menu for user interaction
 */
public class Main {

    /**
     * Start point of the program
     * @param args commandline arguments
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DoublyLinkedList<Song> playlist = new DoublyLinkedList<>();

        int choice;

        do {
            System.out.println("\n--- Playlist Menu ---");
            System.out.println("1. Add song to front");
            System.out.println("2. Add song to back");
            System.out.println("3. Remove song by title");
            System.out.println("4. Remove song by position");
            System.out.println("5. Display playlist");
            System.out.println("6. Start playlist");
            System.out.println("7. Next song");
            System.out.println("8. Previous song");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String t2 = input.nextLine();
                    System.out.print("Artist: ");
                    String a2 = input.nextLine();
                    System.out.print("Duration(mm:ss): ");
                    String d2 = input.nextLine();
                    playlist.addToFront(t2, a2, d2);
                    break;

                case 2:
                    System.out.print("Title: ");
                    String t1 = input.nextLine();
                    System.out.print("Artist: ");
                    String a1 = input.nextLine();
                    System.out.print("Duration(mm:ss): ");
                    String d1 = input.nextLine();
                    playlist.addToBack(t1, a1, d1);
                    break;
                case 3:
                    System.out.print("Enter title to remove: ");
                    String remove = input.nextLine();
                    playlist.removeByTitle(remove);
                    break;

                case 4:
                    System.out.print("Enter position to remove: ");
                    int pos = input.nextInt();
                    input.nextLine();
                    playlist.removeAtPosition(pos);
                    break;

                case 5:
                    playlist.display();
                    break;

                case 6:
                    playlist.start();
                    break;

                case 7:
                    playlist.next();
                    break;

                case 8:
                    playlist.previous();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}