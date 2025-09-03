import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Learnjdbc1 {
    public static void main(String[] args) throws Exception {
        String sql = "SELECT * FROM employee";
        String url = "jdbc:mysql://127.0.0.1:3306/rashmi";
        String user = "root";
        String password = "Rash@25";

        Connection c = DriverManager.getConnection(url,user,password);
        Statement st = c.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()){
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String designation = rs.getString("designation");
            double salary = rs.getDouble("salary");
            String phnum = rs.getString("phnum");
            System.out.println(id + " | " + name + "|" + designation + " | " + phnum + " | " + salary + "| ");
        }
        c.close();

    }
}
