public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist kai = new Artist("Kai River", "rock", 2012);

        Song sunrise = new Song("Sunrise", aru, 185);
        Song midnight = new Song("Midnight", aru, 210);
        Song road = new Song("The Road", kai, 240);
        Song echo = new Song("Sako", kai, 195);

        Artist invalidArtist = new Artist(" ", null, 1800);
        Song invalidSong = new Song("", null, -5);

        System.out.println("Artists:");
        System.out.println(aru);
        System.out.println(kai);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();

        Playlist favorites = new Playlist("Favorites", 10);
        Playlist driving = new Playlist("Driving", 5);

        favorites.add(sunrise);
        favorites.add(midnight);
        favorites.add(road);
        favorites.add(echo);

        driving.add(road);       // The same Song object is shared by two playlists.
        driving.add(sunrise);
        driving.add(echo);

        favorites.playAll();
        favorites.playAll();
        favorites.playAll();
        driving.playAll();

        sunrise.like();
        sunrise.like();
        road.like();
        road.like();
        road.like();

        System.out.println("Shared song plays in both playlists: "
                + favorites.get(2).getPlays() + " and " + driving.get(0).getPlays());

        favorites.moveUp(2);
        System.out.println("After moveUp(2):");
        favorites.printReport();

        Song removed = favorites.remove(3);
        System.out.println("Removed: " + removed);
        System.out.println("Most played: " + favorites.mostPlayed());

        Song[] copy = favorites.getSongs();
        if (copy.length > 0) {
            copy[0] = null;
        }
        System.out.println("Copy test: playlist first song is still "
                + favorites.get(0).getTitle());

        System.out.println();
        System.out.println("Driving playlist:");
        driving.printReport();
    }
}
