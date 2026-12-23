# Assignment 2. Playlist

## 1. What the program does

[3 to 5 sentences: what Artist, Song and Playlist do, how they are connected, what Main shows]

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

[your answer; think: can anyone change an Artist? what could someone do with the real songs array?]

**Why is the link between Playlist and Song an aggregation?**

[your answer; think: what happens to a song when it is removed or the playlist is gone?]

**One bug I met and how I fixed it**

[what went wrong, why, how you fixed it]

## 4. AI use

- Claude: explained the assignment, reviewed and tested my code, found a compile error in LabTests, helped with IntelliJ setup, gave this README template.