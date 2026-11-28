
import java.sql.*;
import java.util.Scanner;

public class LibraryBookManagement {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/library_db";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1. Add Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Search Book by Author");
                System.out.println("5. Display Books by Category");
                System.out.println("6. Update Available Copies");
                System.out.println("7. Display Out of Stock Books");
                System.out.println("8. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    if (copies < 0) {
                        System.out.println("Invalid Copies!");
                        continue;
                    }

                    String q = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(q);

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, author);
                    ps.setString(4, category);
                    ps.setInt(5, copies);

                    ps.executeUpdate();
                    System.out.println("Book Added Successfully!");
                }

                else if (choice == 2) {
                    String q = "SELECT * FROM books";
                    PreparedStatement ps = con.prepareStatement(q);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("book_id") + " " +
                            rs.getString("book_name") + " " +
                            rs.getString("author") + " " +
                            rs.getString("category") + " " +
                            rs.getInt("available_copies")
                        );
                    }
                }

                else if (choice == 3) {
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    String q = "SELECT * FROM books WHERE book_id = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println("Book ID: " + rs.getInt("book_id"));
                        System.out.println("Book Name: " + rs.getString("book_name"));
                        System.out.println("Author: " + rs.getString("author"));
                        System.out.println("Category: " + rs.getString("category"));
                        System.out.println("Available Copies: " + rs.getInt("available_copies"));
                    } else {
                        System.out.println("Book Not Found!");
                    }
                }

                else if (choice == 4) {
                    sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    String q = "SELECT * FROM books WHERE author LIKE ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setString(1, "%" + author + "%");

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("book_id") + " " +
                            rs.getString("book_name") + " " +
                            rs.getString("author")
                        );
                    }
                }

                else if (choice == 5) {
                    sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    String q = "SELECT * FROM books WHERE category = ?";
                    PreparedStatement ps = con.prepareStatement(q);
                    ps.setString(1, category);

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("book_id") + " " +
                            rs.getString("book_name") + " " +
                            rs.getString("author") + " " +
                            rs.getInt("available_copies")
                        );
                    }
                }

                else if (choice == 6) {
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Available Copies: ");
                    int copies = sc.nextInt();

                    if (copies < 0) {
                        System.out.println("Invalid Copies!");
                        continue;
                    }

                    String q = "UPDATE books SET available_copies = ? WHERE book_id = ?";
                    PreparedStatement ps = con.prepareStatement(q);

                    ps.setInt(1, copies);
                    ps.setInt(2, id);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        System.out.println("Copies Updated Successfully!");
                    } else {
                        System.out.println("Book Not Found!");
                    }
                }

                else if (choice == 7) {
                    String q = "SELECT * FROM books WHERE available_copies = 0";
                    PreparedStatement ps = con.prepareStatement(q);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("book_id") + " " +
                            rs.getString("book_name") + " " +
                            rs.getString("author")
                        );
                    }
                }

                else if (choice == 8) {
                    System.out.println("Thank You!");
                    break;
                }

                else {
                    System.out.println("Invalid Choice!");
                }
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
