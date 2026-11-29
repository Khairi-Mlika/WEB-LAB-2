import java.sql.*;

public class TestJDBC {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/isimm_lab2","postgres","khairi");

            PreparedStatement ps = con.prepareStatement("select * from students where section = ?");
            ps.setString(1,"GL");

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getInt("id")+"\t"+rs.getString("name")+"\t"+rs.getDouble("grade"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
