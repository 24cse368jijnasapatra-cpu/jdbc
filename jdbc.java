import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbc1 {
    public static void main(String[] args) {


        String url ="jdbc:mysql://localhost:3306/hotel";
        String user = "root";
        String password = "root";
        String query = "select * from guest;";



        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Driver Loaded");
        }catch(Exception e){
            e.printStackTrace();
        }

        try{
            Connection connection = DriverManager.getConnection(url, user, password);

            System.out.println("Connection Established");

            Statement statement = connection.createStatement();
            System.out.println("Statement Created");
            ResultSet rs = statement.executeQuery(query);
            System.out.println("Query Executed");

            while (rs.next()) {
                int regid = rs.getInt("regid");
                String Guestname = rs.getString("Guestname");
                String contactno = rs.getString("contactno");
                String Address = rs.getString("Address");
                java.sql.Timestamp createdAt = rs.getTimestamp("created_at");

                System.out.println(
                        "ID: " + regid +
                                ", Name: " + Guestname +
                                ", contact: " + contactno +
                                ",Address:" + Address +
                                ",Time:" + createdAt
                );
            }
            

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
}