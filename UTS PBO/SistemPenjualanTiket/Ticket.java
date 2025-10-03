public class Ticket {
    private String ticketId;
    private Event event;
    private String buyerName;

    public Ticket(String ticketId, Event event, String buyerName) {
        this.ticketId = ticketId;
        this.event = event;
        this.buyerName = buyerName;
    }

    public void displayInfo() {
        System.out.println("=============================");
        System.out.println("       TIKET ANDA       ");
        System.out.println("ID Tiket  : " + ticketId);
        System.out.println("Pembeli   : " + buyerName);
        System.out.println("Event     : " + event.getName());
        System.out.printf("Harga     : Rp%,.0f\n", event.getPrice());
        System.out.println("=============================");
    }
}