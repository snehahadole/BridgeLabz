import java.util.Scanner;

public class Assi_4 {

    static boolean[][][] seats = new boolean[3][5][8];

    static void viewSeats(int hall) {
        System.out.println("Hall " + (hall + 1));

        System.out.print("  ");
        for (int i = 1; i <= 8; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print((char)('A' + i) + " ");

            for (int j = 0; j < 8; j++) {
                if (seats[hall][i][j]) {
                    System.out.print("B ");
                } else {
                    System.out.print("A ");
                }
            }
            System.out.println();
        }
    }

    static void bookTickets(Scanner sc) {
        System.out.print("Select hall (1-3): ");
        int hall = sc.nextInt();
        sc.nextLine();

        while (true) {
            System.out.print("Enter row (A-E) or DONE: ");
            String row = sc.nextLine();

            if (row.equalsIgnoreCase("DONE")) {
                break;
            }

            if (row.length() != 1 ||
                row.charAt(0) < 'A' || row.charAt(0) > 'E') {
                System.out.println("Invalid row.");
                continue;
            }

            System.out.print("Enter seat (1-8): ");
            int seat = sc.nextInt();
            sc.nextLine();

            if (seat < 1 || seat > 8) {
                System.out.println("Invalid seat.");
                continue;
            }

            int rowNumber = row.toUpperCase().charAt(0) - 'A';

            if (seats[hall - 1][rowNumber][seat - 1]) {
                System.out.println("Seat already booked. Try again.");
                continue;
            }

            seats[hall - 1][rowNumber][seat - 1] = true;

            System.out.println("Seat " + row.toUpperCase() + seat +
                    " booked successfully!");
        }
    }

    static void cancelBooking(Scanner sc) {
        System.out.print("Select hall (1-3): ");
        int hall = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter row (A-E): ");
        String row = sc.nextLine();

        System.out.print("Enter seat (1-8): ");
        int seat = sc.nextInt();
        sc.nextLine();

        int rowNumber = row.toUpperCase().charAt(0) - 'A';

        if (seats[hall - 1][rowNumber][seat - 1]) {
            seats[hall - 1][rowNumber][seat - 1] = false;
            System.out.println("Booking cancelled successfully.");
        } else {
            System.out.println("Seat was not booked.");
        }
    }

    static void hallSummary(int hall) {
        int booked = 0;
        int total = 5 * 8;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                if (seats[hall][i][j]) {
                    booked++;
                }
            }
        }

        int available = total - booked;
        double percentage = (booked * 100.0) / total;

        System.out.println("Total seats: " + total);
        System.out.println("Booked: " + booked);
        System.out.println("Available: " + available);
        System.out.println("Booking %: " + percentage + "%");
    }

    static void finalSummary() {
        int totalBooked = 0;

        System.out.println("\n=== Final Summary ===");

        for (int h = 0; h < 3; h++) {
            int booked = 0;

            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 8; j++) {
                    if (seats[h][i][j]) {
                        booked++;
                    }
                }
            }

            totalBooked = totalBooked + booked;

            System.out.println("Hall " + (h + 1) + " Booked: " + booked);
        }

        System.out.println("Total tickets booked: " + totalBooked);
        System.out.println("Total revenue: Rs." + (totalBooked * 250));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Movie Theater ===");
            System.out.println("1. View Available Seats");
            System.out.println("2. Book Tickets");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Hall Summary");
            System.out.println("5. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Select hall (1-3): ");
                int hall = sc.nextInt();

                if (hall >= 1 && hall <= 3) {
                    viewSeats(hall - 1);
                } else {
                    System.out.println("Invalid hall.");
                }

            } else if (choice == 2) {
                bookTickets(sc);

            } else if (choice == 3) {
                cancelBooking(sc);

            } else if (choice == 4) {
                System.out.print("Select hall (1-3): ");
                int hall = sc.nextInt();

                if (hall >= 1 && hall <= 3) {
                    hallSummary(hall - 1);
                } else {
                    System.out.println("Invalid hall.");
                }

            } else if (choice == 5) {
                finalSummary();
                System.out.println("Thank you!");
                break;

            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}