import java.util.Scanner;

class HotelBillSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        String bill = "";

        System.out.println("=== Welcome to Hotel ===");

        while (true) {
            System.out.println("\nSelect your item:");
            System.out.println("1) Fried Rice");
            System.out.println("2) Noodles");
            System.out.println("3) Biryani");
            System.out.println("4) Side Dish");
            System.out.println("5) Finish Order");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            String item = "";
            int price = 0;

            if (choice == 1) {
                System.out.println("A) Veg Rice (60)");
                System.out.println("B) Chicken Rice (80)");
                System.out.println("C) Egg Rice (70)");
                System.out.print("Enter A/B/C: ");
                char ch = sc.next().toUpperCase().charAt(0);
                if (ch == 'A') { item = "Veg Fried Rice"; price = 60; }
                else if (ch == 'B') { item = "Chicken Fried Rice"; price = 80; }
                else if (ch == 'C') { item = "Egg Fried Rice"; price = 70; }
            }

            else if (choice == 2) {
                System.out.println("A) Veg Noodles (70)");
                System.out.println("B) Chicken Noodles (90)");
                System.out.println("C) Egg Noodles (80)");
                System.out.print("Enter A/B/C: ");
                char ch = sc.next().toUpperCase().charAt(0);
                if (ch == 'A') { item = "Veg Noodles"; price = 70; }
                else if (ch == 'B') { item = "Chicken Noodles"; price = 90; }
                else if (ch == 'C') { item = "Egg Noodles"; price = 80; }
            }

            else if (choice == 3) {
                System.out.println("A) Veg Biryani (100)");
                System.out.println("B) Chicken Biryani (150)");
                System.out.println("C) Mutton Biryani (200)");
                System.out.print("Enter A/B/C: ");
                char ch = sc.next().toUpperCase().charAt(0);
                if (ch == 'A') { item = "Veg Biryani"; price = 100; }
                else if (ch == 'B') { item = "Chicken Biryani"; price = 150; }
                else if (ch == 'C') { item = "Mutton Biryani"; price = 200; }
            }

            else if (choice == 4) {
                System.out.println("A) Chicken 65(100 gm) (50)");
                System.out.println("B) Chicken Lollipop(5 piece) (100)");
                System.out.println("C) Gobi Fry (₹100)");
                System.out.print("Enter A/B/C: ");
                char ch = sc.next().toUpperCase().charAt(0);
                if (ch == 'A') { item = "Chicken 65"; price = 180; }
                else if (ch == 'B') { item = "Chicken Lollipop"; price = 200; }
                else if (ch == 'C') { item = "Gobi Fry"; price = 100; }
            }

            else if (choice == 5) {
                break;
            }

            if (!item.equals("")) {
                System.out.print("Enter number of plates: ");
                int qty = sc.nextInt();
                int amt = price * qty;
                total += amt;
                bill += item + " x " + qty + " = " + amt + "\n";
            }
        }

        System.out.println("\n===== BILL SUMMARY =====");
        System.out.println(bill);
        System.out.println("Total Amount: " + total);
        System.out.println("=========================");

        System.out.print("Confirm order? (yes/no): ");
        String confirm = sc.next();
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println(" Order Confirmed! Thank you!");
        } else {
            System.out.println(" Order Cancelled.");
        }
    }
}
