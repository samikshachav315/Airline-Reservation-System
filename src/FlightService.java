import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FlightService {
    public void viewFlights() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM flights";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("flight_id") + " " +
                        rs.getString("flight_name") + " " +
                        rs.getString("source") + " -> " +
                        rs.getString("destination") + " Price: " +
                        rs.getDouble("price")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}=