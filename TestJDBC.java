import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;

// JDBC 2

public class TestJDBC {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/isimm_lab2", "postgres",
                    "khairi");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from students");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getDouble("grade"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}