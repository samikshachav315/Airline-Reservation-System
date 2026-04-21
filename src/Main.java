import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        FlightService flightService = new FlightService();
        BookingService bookingService = new BookingService();

        while (true) {
            System.out.println("\n--- Airline Reservation System ---");
            System.out.println("1. Register User");
            System.out.println("2. View Flights");
            System.out.println("3. Book Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: userService.registerUser(); break;
                case 2: flightService.viewFlights(); break;
                case 3: bookingService.bookTicket(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }
}