import java.sql.*;
import java.util.*;

class LibrarySystemDB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. DB Connection Details
        String url = "jdbc:mysql://localhost:3306/librarydb";
        String user = "root";
        String pass = "";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            while (true) {
                System.out.println("\n--- Library Menu ---");
                System.out.println("1. Add Book");
                System.out.println("2. Issue Book");
                System.out.println("3. Return Book");
                System.out.println("4. View All Books");
                System.out.println("5. View Issued Books");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Title: ");
                        String title = sc.next();
                        System.out.print("Enter Author: ");
                        String author = sc.next();

                        String q1 = "INSERT INTO books VALUES (?, ?, ?, FALSE)";
                        PreparedStatement ps1 = con.prepareStatement(q1);
                        ps1.setInt(1, id);
                        ps1.setString(2, title);
                        ps1.setString(3, author);
                        ps1.executeUpdate();
                        System.out.println("Book added!");
                        break;

                    case 2:
                        System.out.print("Enter Book ID to issue: ");
                        int iid = sc.nextInt();

                        String q2 = "UPDATE books SET issued = TRUE WHERE id = ? AND issued = FALSE";
                        PreparedStatement ps2 = con.prepareStatement(q2);
                        ps2.setInt(1, iid);

                        int updated1 = ps2.executeUpdate();
                        if (updated1 > 0)
                            System.out.println("Book issued!");
                        else
                            System.out.println("Book cannot be issued (maybe already issued)");
                        break;

                    case 3:
                        System.out.print("Enter Book ID to return: ");
                        int rid = sc.nextInt();

                        String q3 = "UPDATE books SET issued = FALSE WHERE id = ? AND issued = TRUE";
                        PreparedStatement ps3 = con.prepareStatement(q3);
                        ps3.setInt(1, rid);

                        int updated2 = ps3.executeUpdate();
                        if (updated2 > 0)
                            System.out.println("Book returned!");
                        else
                            System.out.println("Book is not issued currently.");
                        break;

                    case 4:
                        String q4 = "SELECT * FROM books";
                        Statement st4 = con.createStatement();
                        ResultSet rs4 = st4.executeQuery(q4);

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("id") + " - " + 
                                rs4.getString("title") + " - " +
                                rs4.getString("author") + " - Issued: " + 
                                rs4.getBoolean("issued")
                            );
                        }
                        break;

                    case 5:
                        String q5 = "SELECT * FROM books WHERE issued = TRUE";
                        Statement st5 = con.createStatement();
                        ResultSet rs5 = st5.executeQuery(q5);

                        while (rs5.next()) {
                            System.out.println(
                                rs5.getInt("id") + " - " +
                                rs5.getString("title") + " - " +
                                rs5.getString("author")
                            );
                        }
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        con.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
