import java.sql.*;

public class DemoJDBC {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
/*
 import package
 load and register
 create connection
 create statement
 execute statement
 process the result
 close
*/
    String url = "jdbc:postgresql://localhost:5432/demo";
    String uname = "postgres";
    String pass = "Abhi@2005";
    String sql ="insert into student values (5,'John',48)";

    /*
    // int sid= 101;
    // int sname = "Max";
    // int marks = 48;
    // String sql ="insert into student values (" + sid + ",'" + sname + "',"+marks+ ")"; this is not good way of writing


    // using Prepared Statement
    String sql ="insert into student values (?,?,?)";
    PreparedStatement st = con.prepareStatement(sql);
    st.setInt(1,sid);
    st.setString(2,sname);
    st.setInt(3,marks);
    st.execute();

    */



    Class.forName("org.postgresql.Driver"); //load and registe
    Connection con = DriverManager.getConnection(url,uname,pass);
    System.out.println("Conection Established");
    Statement st  = con.createStatement();

    // Read
//    ResultSet rs = st.executeQuery(sql);
////    rs.next();
////    String name = rs.getString("sname");
////    System.out.println(name);
//
//    while(rs.next()){
//        System.out.print(rs.getInt(1)+" - ");
//        System.out.print(rs.getString(2)+" - ");
//        System.out.println(rs.getInt(3)+" - ");
//    }


    //Insert
    boolean status = st.execute(sql);
    System.out.println(status);
    con.close();
    System.out.println("Connection Closed");

    }
}
