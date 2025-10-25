public class DoublyLinkedPlaylist {
    public Song head;
    public Song tail;
    public Song current;

    public DoublyLinkedPlaylist() {
        this.head = null;
        this.tail = null;
    }

    public void addSong(String title) {
        Song newSong = new Song(title);
        if (this.head == null) {
            this.head = newSong;
            this.tail = newSong;
        } else {
            this.tail.next = newSong;
            newSong.prev = this.tail;
            this.tail = newSong;
        }
    }

    public void nextSong() {
        if (this.current == null) {
            this.current = this.head;
        } else if (this.current.next != null) {
            this.current = this.current.next;
        } else {
            System.out.println("End of playlist.");
            return;
        }

        if (this.current == this.head) {
            System.out.println("Start of playlist.");
        }

        System.out.println("Now playing: " + this.current.title);
    }

    public void previousSong() {
        if (this.current != null && this.current.prev != null) {
            this.current = this.current.prev;
            System.out.println("Now playing: " + this.current.title);
        }
    }

    public void printPlaylist() {
        Song temp = this.head;
        while (temp != null) {
            System.out.println(temp.title);
            temp = temp.next;
        }
    }
}
