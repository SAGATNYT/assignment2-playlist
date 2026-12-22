# Assignment 2 — Playlist

## What the program does
This Java program models artists, songs, and playlists in a small music app. An artist has fixed information, and each song refers to one artist. A song counts its plays and likes, while a playlist stores songs in a fixed order using an array. The same song object can be shared by multiple playlists. The program demonstrates adding, removing, reordering, playing, liking, and reporting songs.

## Class diagram
See [docs/classes.png](docs/classes.png).

## Compile and run
Requires Java 17 or newer. Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

The `docs/screenshots/` folder is reserved for screenshots of the program output and successful tests. Add your own screenshots after running the program.

## Encapsulation and aggregation
`getArtist()` may return the artist object itself because `Artist` is immutable: all its fields are final and it has no setters. `getSongs()` must return a new array because returning the playlist's internal array would let outside code replace or rearrange the playlist's elements.

The relationship between `Playlist` and `Song` is aggregation because a song can exist without a playlist and the same song object can belong to more than one playlist.

One possible bug during development is forgetting to set the last array cell to `null` after removing a song. The remove method avoids this by shifting later songs left, decreasing `count`, and clearing the newly unused last cell.

## AI use
AI tool: ChatGPT. It was used to help draft and check the Java classes, test cases, and this README. Review the code, run it, and make sure you can explain every method during the defense.
