public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        //normal
        Artist yeat = new Artist("Yeat", "rage", 2021);
        check("Artist toString with year", yeat.toString().equals("Yeat (rage, since 2021)"));

        Song s1 = new Song("Twizzy Rich", yeat, 162);
        s1.play();
        s1.play();
        boolean liked = s1.like();
        check("Song play, like and duration", liked && s1.getPlays() == 2 && s1.likeRate() == 0.5 && s1.duration().equals("2:42"));

        Playlist p = new Playlist("Up 2 Me", 5);
        Song s2 = new Song("Money so big", yeat, 161);
        p.add(s1);
        p.add(s2);
        p.moveUp(1);
        check("moveUp swaps songs", p.get(0) == s2 && p.get(1) == s1);

        Song rem = p.remove(0);
        check("Playlist remove works", rem == s2 && p.getCount() == 1 && p.get(0) == s1);

        //boundary
        Artist old = new Artist("Old", "hip-hop", 1900);
        check("Year 1900 is valid", old.getDebutYear() == 1900 && old.isActiveIn(1900));

        Song longSong = new Song("Long", yeat, 3600);
        check("Seconds 3600 is valid", longSong.getSeconds() == 3600 && longSong.duration().equals("60:00"));

        check("Cannot like without play", !longSong.like() && longSong.likeRate() == 0.0);

        //invalid
        Artist badArtist = new Artist(null, "", 1000);
        check("Invalid artist", badArtist.getName().equals("Unknown artist") && badArtist.getGenre().equals("other") && badArtist.getDebutYear() == 0);

        Song badSong = new Song("", null, 9999);
        check("Invalid song", badSong.getTitle().equals("Untitled") && badSong.getArtist().getName().equals("Unknown artist") && badSong.duration().equals("-:--"));

        check("No null or duplicate in playlist", !p.add(null) && !p.add(s1));

        // copy check
        Song[] copy = p.getSongs();
        copy[0] = null;

        check("getSongs returns a copy", p.get(0) == s1);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}