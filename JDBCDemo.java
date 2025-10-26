import java.sql.*;
import java.util.*;

public class JDBCDemo {

    static final String URL = "jdbc:mysql://localhost:3306/companydb"; // change as needed
    static final String USER = "root";     // your MySQL username
    static final String PASS = "root";     // your MySQL password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            con.setAutoCommit(false);
            System.out.println("✅ Connected to MySQL database!");

            while (true) {
                System.out.println("\n====== JDBC MENU ======");
                System.out.println("1. View Employees");
                System.out.println("2. Product CRUD Operations");
                System.out.println("3. Student Management (MVC style)");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> showEmployees(con);
                    case 2 -> productMenu(con, sc);
                    case 3 -> studentMenu(con, sc);
                    case 4 -> {
                        con.close();
                        System.out.println("Goodbye!");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid option!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void showEmployees(Connection con) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Employee");
        System.out.println("\nEmpID\tName\t\tSalary");
        System.out.println("-------------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt("EmpID") + "\t" +
                               rs.getString("Name") + "\t" +
                               rs.getDouble("Salary"));
        }
        rs.close();
        st.close();
    }

    static void productMenu(Connection con, Scanner sc) throws SQLException {
        while (true) {
            System.out.println("\n--- Product Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> insertProduct(con, sc);
                case 2 -> viewProducts(con);
                case 3 -> updateProduct(con, sc);
                case 4 -> deleteProduct(con, sc);
                case 5 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void insertProduct(Connection con, Scanner sc) throws SQLException {
        String sql = "INSERT INTO Product (ProductName, Price, Quantity) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        ps.setString(1, sc.nextLine());
        System.out.print("Enter Price: ");
        ps.setDouble(2, sc.nextDouble());
        System.out.print("Enter Quantity: ");
        ps.setInt(3, sc.nextInt());
        ps.executeUpdate();
        con.commit();
        System.out.println("✅ Product added successfully!");
    }

    static void viewProducts(Connection con) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Product");
        System.out.println("\nProductID\tName\t\tPrice\tQuantity");
        System.out.println("-----------------------------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t\t" +
                               rs.getString(2) + "\t\t" +
                               rs.getDouble(3) + "\t" +
                               rs.getInt(4));
        }
        rs.close();
        st.close();
    }

    static void updateProduct(Connection con, Scanner sc) throws SQLException {
        String sql = "UPDATE Product SET Price=?, Quantity=? WHERE ProductID=?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter ProductID: ");
        int id = sc.nextInt();
        System.out.print("Enter new Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter new Quantity: ");
        int qty = sc.nextInt();
        ps.setDouble(1, price);
        ps.setInt(2, qty);
        ps.setInt(3, id);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            con.commit();
            System.out.println("✅ Product updated!");
        } else {
            con.rollback();
            System.out.println("❌ Product not found!");
        }
    }

    static void deleteProduct(Connection con, Scanner sc) throws SQLException {
        String sql = "DELETE FROM Product WHERE ProductID=?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter ProductID: ");
        ps.setInt(1, sc.nextInt());
        int rows = ps.executeUpdate();
        if (rows > 0) {
            con.commit();
            System.out.println("✅ Product deleted!");
        } else {
            con.rollback();
            System.out.println("❌ Product not found!");
        }
    }

    static void studentMenu(Connection con, Scanner sc) throws SQLException {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addStudent(con, sc);
                case 2 -> viewStudents(con);
                case 3 -> updateStudent(con, sc);
                case 4 -> deleteStudent(con, sc);
                case 5 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent(Connection con, Scanner sc) throws SQLException {
        String sql = "INSERT INTO Student (StudentID, Name, Department, Marks) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter StudentID: ");
        ps.setInt(1, sc.nextInt());
        sc.nextLine();
        System.out.print("Enter Name: ");
        ps.setString(2, sc.nextLine());
        System.out.print("Enter Department: ");
        ps.setString(3, sc.nextLine());
        System.out.print("Enter Marks: ");
        ps.setDouble(4, sc.nextDouble());
        ps.executeUpdate();
        con.commit();
        System.out.println("✅ Student added successfully!");
    }

    static void viewStudents(Connection con) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Student");
        System.out.println("\nID\tName\t\tDept\tMarks");
        System.out.println("-------------------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t" +
                               rs.getString(2) + "\t" +
                               rs.getString(3) + "\t" +
                               rs.getDouble(4));
        }
        rs.close();
        st.close();
    }

    static void updateStudent(Connection con, Scanner sc) throws SQLException {
        String sql = "UPDATE Student SET Name=?, Department=?, Marks=? WHERE StudentID=?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter StudentID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Name: ");
        ps.setString(1, sc.nextLine());
        System.out.print("Enter new Department: ");
        ps.setString(2, sc.nextLine());
        System.out.print("Enter new Marks: ");
        ps.setDouble(3, sc.nextDouble());
        ps.setInt(4, id);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            con.commit();
            System.out.println("✅ Student updated!");
        } else {
            con.rollback();
            System.out.println("❌ Student not found!");
        }
    }

    static void deleteStudent(Connection con, Scanner sc) throws SQLException {
        String sql = "DELETE FROM Student WHERE StudentID=?";
        PreparedStatement ps = con.prepareStatement(sql);
        System.out.print("Enter StudentID to delete: ");
        ps.setInt(1, sc.nextInt());
        int rows = ps.executeUpdate();
        if (rows > 0) {
            con.commit();
            System.out.println("✅ Student deleted!");
        } else {
            con.rollback();
            System.out.println("❌ Student not found!");
        }
    }
}
