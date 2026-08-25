# Java Music Playlist Manager

A music playlist management application built in Java using a custom
doubly linked list. The application allows users to add, remove, and
navigate through songs while demonstrating core data structures and
object-oriented programming concepts.

## How to Run

1. Clone this repository.
2. Open the project in a Java IDE such as IntelliJ IDEA or Eclipse.
3. Compile the Java source files.
4. Run the main application class.


## Features

- Add and remove songs from a playlist
- Navigate forward and backward between tracks
- Insert songs at specific positions
- Display song and playlist information
- Handles edge cases when modifying the beginning and end of the playlist

## Technologies & Concepts

- Java
- Doubly Linked Lists
- Object-Oriented Programming
- Inheritance
- Polymorphism
- Interfaces
- Data Structures

## Implementation

The playlist is implemented using a custom doubly linked list rather
than Java's built-in ArrayList. Each song is connected using `next`
and `prev` references, allowing the playlist to efficiently navigate
both forward and backward.

The `Song` class extends a `Media` class to reuse common attributes,
while a `Displayable` interface separates playlist functionality from
display behavior.

## What I Learned

This project strengthened my understanding of linked data structures,
particularly reference management when inserting and removing nodes.
Testing edge cases such as removing the first or last song helped me
develop stronger debugging and problem-solving skills.

## Future Improvements

- Implement faster song searching using a HashMap
- Add playlist shuffle functionality
- Track total playlist duration
- Improve the user interface
