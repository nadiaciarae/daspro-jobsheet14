public class PengunjungCafe22 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Visitor Name List:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");     
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    }
}