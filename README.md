# Assignment 2. Playlist

## 1. What the program does

The program is a simple imitation of a music app. There are artists, who can have multiple playlists and songs, and songs, which can belong only to one artist and many playlists. Artist owns one or many songs and has a debut year and his genre. Song can be played and liked. Playlist is a class that manages everything associated with songs and artists. Playlist can add and remove songs, change their top and give information. Main shows all the operations done regarding objects with these classes. 


![Class diagram](docs/classes.png)

## 2. How to compile and run

Java 17 or newer is required.

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**

Artist class cannot be changed, while song array in playlist is changeable, so original playlist's data integrity can be violated.


**Why is the link between Playlist and Song an aggregation?**

If song is removed from playlist or playlist is deleted, song object continue to exist.

**One bug I met and how I fixed it**

likes / plays always returned 0, because it was integer division and was fixed by adding (double) in front

## 4. AI use

- Claude: explained the assignment, reviewed and tested my code, found a compile error in LabTests, helped with IntelliJ setup, gave this README template.