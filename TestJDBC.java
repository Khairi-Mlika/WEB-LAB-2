import java.sql.*;

public class TestJDBC {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/isimm_lab2", "postgres",
                    "khairi");

            PreparedStatement ps = con.prepareStatement("insert into students(name,section,grade) values (?,?,?)");
            ps.setString(1, "Khairi");
            ps.setString(2, "ING");
            ps.setDouble(3, 17.5);

            int n = ps.executeUpdate();
            System.out.println("Number of records inserted: " + n);

            ps = con.prepareStatement("Update students set section = ? where name = ?");
            ps.setString(1, "LI");
            ps.setString(2, "Khairi");

            n = ps.executeUpdate();
            System.out.println("Number of records updated: " + n);

            ps = con.prepareStatement("delete from students where name = ?");
            ps.setString(1, "Khairi");

            n = ps.executeUpdate();
            System.out.println("Number of records deleted: " + n);

            ps.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
