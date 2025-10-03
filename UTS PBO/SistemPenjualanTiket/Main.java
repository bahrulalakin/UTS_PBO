import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Event> events = new ArrayList<>();
    private static List<Ticket> tickets = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        events.add(new Concert("Konser Pop", 500000, 50, "Raisa"));
        events.add(new Event("Pameran Seni", 150000, 100));
        int pilihan = -1;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            try {
                String input = scanner.nextLine();
                pilihan = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input salah! Harap masukkan hanya angka.");
                pilihan = -1;
                continue;
            }
            switch (pilihan) {
                case 1: lihatEvent(); 
                break;
                case 2: beliTiket();
                break;
                case 3: lihatTiket();
                break;

                case 0: System.out.println("Terima kasih telah menggunakan sistem!");
                break;
                default: System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 0);
        scanner.close();
    }

    public static void tampilkanMenu() {
        System.out.println("\n===== MENU SISTEM TIKET =====");
        System.out.println("1. Lihat Event Tersedia");
        System.out.println("2. Beli Tiket");
        System.out.println("3. Lihat Tiket yang Sudah Dibeli");
        System.out.println("0. Keluar");
        System.out.println("=============================");
    }

    public static void lihatEvent() {
        System.out.println("\n--- DAFTAR EVENT TERSEDIA ---");
        if (events.isEmpty()) {
            System.out.println("Saat ini belum ada event yang tersedia.");
            return;
        }
        for (int i = 0; i < events.size(); i++) {
            System.out.println("Nomor Event: " + (i + 1));
            events.get(i).displayInfo();
            System.out.println("-----------------------------");
        }
    }

    public static void beliTiket() {
        lihatEvent();
        if (events.isEmpty()) return;
        int eventIndex;
        try {
            System.out.print("Pilih nomor event yang ingin dibeli: ");
            String input = scanner.nextLine();
            eventIndex = Integer.parseInt(input) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Input nomor tidak valid. Pembelian dibatalkan.");
            return;
        }
        if (eventIndex < 0 || eventIndex >= events.size()) {
            System.out.println("Nomor event tidak ada. Pembelian dibatalkan.");
            return;
        }
        Event selectedEvent = events.get(eventIndex);
        if (selectedEvent.getStock() <= 0) {
            System.out.println("Maaf, tiket untuk '" + selectedEvent.getName() + "' sudah habis.");
            return;
        }
        System.out.print("Masukkan nama Anda: ");
        String buyerName = scanner.nextLine();
        selectedEvent.decreaseStock();
        String ticketId = "TKT" + (tickets.size() + 1);
        Ticket newTicket = new Ticket(ticketId, selectedEvent, buyerName);
        tickets.add(newTicket);
        System.out.println("\n--- PEMBELIAN TIKET BERHASIL! ---");
        newTicket.displayInfo();
    }

    public static void lihatTiket() {
        System.out.println("\n--- DAFTAR TIKET YANG DIBELI ---");
        if (tickets.isEmpty()) {
            System.out.println("Anda belum membeli tiket apapun.");
            return;
        }
        for (Ticket ticket : tickets) {
            ticket.displayInfo();
        }
    }
}