public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        // Normal cases
        check("artist stores name", artist.getName().equals("Aru Nova"));
        check("artist active after debut", artist.isActiveIn(2020));
        Song song = new Song("Sunrise", artist, 185);
        check("song duration is 3:05", song.duration().equals("3:05"));
        song.play();
        check("play increments plays", song.getPlays() == 1);

        // Boundary cases
        Artist earliest = new Artist("Old", "jazz", 1900);
        Artist latest = new Artist("New", "pop", 2026);
        check("year 1900 is accepted", earliest.getDebutYear() == 1900);
        check("year 2026 is accepted", latest.getDebutYear() == 2026);
        Playlist oneSlot = new Playlist("One", 1);
        check("capacity lower boundary becomes 1", oneSlot.getCapacity() == 1);

        // Invalid cases
        Artist badArtist = new Artist(" ", "", 1899);
        Song badSong = new Song(null, null, 0);
        check("invalid artist values become unknown", badArtist.getName().equals("Unknown artist")
                && badArtist.getGenre().equals("other") && badArtist.getDebutYear() == 0);
        check("invalid song values become unknown", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist") && badSong.duration().equals("-:--"));
        check("unknown debut year is never active", !badArtist.isActiveIn(2026));

        // Playlist behavior and copy check
        Playlist playlist = new Playlist("Test", 2);
        Song a = new Song("A", artist, 60);
        Song b = new Song("B", artist, 120);
        check("add accepts song", playlist.add(a));
        check("same object cannot be added twice", !playlist.add(a));
        check("null cannot be added", !playlist.add(null));
        check("add second song", playlist.add(b));
        check("full playlist rejects another song", !playlist.add(new Song("C", artist, 30)));
        check("moveUp swaps songs", playlist.moveUp(1) && playlist.get(0) == b);
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns a separate array", playlist.get(0) == b);
        check("remove closes the gap", playlist.remove(0) == b && playlist.getCount() == 1
                && playlist.get(0) == a);
        check("invalid index returns null", playlist.get(-1) == null);

        Song likeSong = new Song("Like test", artist, 90);
        check("like before play fails", !likeSong.like());
        likeSong.play();
        check("one like per play succeeds", likeSong.like());
        check("second like for same play fails", !likeSong.like());
        check("like rate is 1.0", likeSong.likeRate() == 1.0);

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
