import java.sql.*;

public class FeesManagement {

    private Connection con;

    public FeesManagement(Connection con) {
        this.con = con;
    }

    // LOGIN
    public boolean login(int roll, String password) {
        try {
            String q = "SELECT * FROM fees WHERE roll=? AND password=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, roll);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    // SHOW FEE DETAILS
    public void showDetails(int roll) {
        try {
            String q = "SELECT * FROM fees WHERE roll=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, roll);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double total = rs.getDouble("total_fees");
                double paid = rs.getDouble("amount_paid");
                double bal = total - paid;

                System.out.println("\n------ FEE DETAILS ------");
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Total Fees : " + total);
                System.out.println("Paid       : " + paid);
                System.out.println("Balance    : " + bal);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // PAYMENT
    public void makePayment(int roll, double amount) {
        try {
            String q = "UPDATE fees SET amount_paid = amount_paid + ? WHERE roll=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setDouble(1, amount);
            ps.setInt(2, roll);
            ps.executeUpdate();

            System.out.println("\nPayment Successful!");
            generateReceipt(roll); // Auto-generate receipt
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // GENERATE RECEIPT
    public void generateReceipt(int roll) {
        try {
            String q = "SELECT * FROM fees WHERE roll=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, roll);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double total = rs.getDouble("total_fees");
                double paid = rs.getDouble("amount_paid");
                double bal = total - paid;

                System.out.println("\n======= PAYMENT RECEIPT =======");
                System.out.println("Name        : " + rs.getString("name"));
                System.out.println("Roll Number : " + rs.getInt("roll"));
                System.out.println("Total Fees  : " + total);
                System.out.println("Amount Paid : " + paid);
                System.out.println("Balance     : " + bal);
                System.out.println("Date        : " + java.time.LocalDate.now());
                System.out.println("===============================");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
