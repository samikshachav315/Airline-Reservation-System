import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BookingService {
    public void bookTicket() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        System.out.print("Enter Flight ID: ");
        int flightId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO bookings(user_id,flight_id,passenger_name) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setInt(2, flightId);
            ps.setString(3, name);

            ps.executeUpdate();
            System.out.println("Ticket Booked Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}