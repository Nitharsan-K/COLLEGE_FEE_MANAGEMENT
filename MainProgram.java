import java.sql.Connection;
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("Database not connected!");
            return;
        }

        FeesManagement fm = new FeesManagement(con);
        Scanner sc = new Scanner(System.in);

        try {
            // LOGIN FIRST
            System.out.println("===== COLLEGE FEE PAYMENT SYSTEM =====");
            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            System.out.print("Enter Password: ");
            String pwd = sc.next();

            if (!fm.login(roll, pwd)) {
                System.out.println("Invalid Login! Exiting...");
                return; // Scanner will be closed in finally
            }

            System.out.println("Login Successful!");

            // OPERATIONS MENU
            while (true) {
                System.out.println("\n----- MENU -----");
                System.out.println("1. Show Fee Details");
                System.out.println("2. Pay Fees");
                System.out.println("3. Logout");
                System.out.print("Choose: ");
                int op = sc.nextInt();

                if (op == 1) {
                    fm.showDetails(roll);
                } 
                else if (op == 2) {
                    System.out.print("Enter Amount to Pay: ");
                    double amt = sc.nextDouble();
                    fm.makePayment(roll, amt); // Auto receipt
                } 
                else if (op == 3) {
                    System.out.println("Logged Out. Goodbye!");
                    break;
                } 
                else {
                    System.out.println("Invalid Option!");
                }
            }
        }

        finally {
            sc.close();   
            System.out.println("thankyou");
        }
    }
}
