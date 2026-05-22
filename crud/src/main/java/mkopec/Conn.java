package mkopec;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conn {
    public static Connection MyCon(){
         Connection conn = null;
         if (conn ==null) {
            try {
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/biblioteka","root","");
            } catch (SQLException e) {
                e.printStackTrace();
            }
         }
        return conn;
    }
}
