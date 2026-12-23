public class Main{
    public static void main(String[] args) {
        Artist yeat = new Artist("Yeat", "rage", 2021);
        Artist carti = new Artist("Playboi Carti", "hip-hop", 2015);
        Artist invalidTravis = new Artist(null, "", 1000);

        System.out.println("Invalid artist - " + invalidTravis);

        Song twizzyRich = new Song("Twizzy Rich", yeat, 162);
        Song moneySoBig = new Song("Monëy so big", yeat, 161);
        Song a = new Song("Arman", yeat, 180);
        Song rockstarMade = new Song("Rockstar Made", carti, 194);
        Song onThatTime = new Song("On That Time", carti, 102);
        Song inv = new Song("", null, 9999);

        System.out.println("Invalid song - " + inv);
        System.out.println();

        Playlist up2me = new Playlist("Up 2 Më", 22);
        Playlist wholeLottaRed = new Playlist("Whole Lotta Red", 24);

        up2me.add(twizzyRich);
        up2me.add(moneySoBig);
        up2me.add(rockstarMade);

        wholeLottaRed.add(twizzyRich);
        wholeLottaRed.add(onThatTime);
        wholeLottaRed.add(a);

        up2me.playAll();
        up2me.playAll();
        wholeLottaRed.playAll();

        twizzyRich.like();
        moneySoBig.like();
        onThatTime.like();

        System.out.println("Up 2 Më");
        up2me.printReport();
        System.out.println();

        System.out.println("Whole Lotta Red");
        wholeLottaRed.printReport();
        System.out.println();

        System.out.println("Shared song plays in first playlist: " + up2me.get(0).getPlays());
        System.out.println("Shared song plays in second: " + wholeLottaRed.get(0).getPlays());
        System.out.println();

        System.out.println("Most played in up2me: " + up2me.mostPlayed());
        up2me.moveUp(2);
        System.out.println("After moveUp(2) in up2me:");
        up2me.printReport();
        System.out.println();

        Song removed = up2me.remove(1);
        System.out.println("Removed from up2me: " + removed);
        up2me.printReport();
        System.out.println();

        Song[] copy = up2me.getSongs();
        copy[0] = null;
        System.out.println("Original's first song after deleting in copy: " + up2me.get(0));
    }
}
