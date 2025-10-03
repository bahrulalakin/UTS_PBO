public class Concert extends Event {
    private String artist;

    public Concert(String name, double price, int stock, String artist) {
        super(name, price, stock);
        this.artist = artist;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Artis      : " + artist);
    }
}
