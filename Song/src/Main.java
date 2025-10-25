public class Main {
    public static void main(String[] args) {
        DoublyLinkedPlaylist playlist = new DoublyLinkedPlaylist();
        playlist.addSong("Song A");
        playlist.addSong("Song B");
        playlist.addSong("Song C");
        playlist.printPlaylist();

        playlist.nextSong(); // Should play Song A
        playlist.printPlaylist(); // Print current playlist
        playlist.nextSong(); // Should play Song B
        playlist.nextSong(); // Should play Song C
        playlist.previousSong(); // Should go back to Song B
        playlist.nextSong(); // Should play Song C
        playlist.nextSong(); // Should indicate end of playlist
    }
}
