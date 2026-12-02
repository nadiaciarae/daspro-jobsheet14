public class Kafe22 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Welcome, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("You are a member. Get a 10% discount on every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Grilled Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Please select the menu you want.");
    }

    public static void main(String[] args) {
        Menu("Budi", false);
    }
}