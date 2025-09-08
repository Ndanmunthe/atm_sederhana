package bank.management.system;

import java.sql.*;

public class Conn{
    Connection c;
    Statement s;
    public Conn(){  
        try{  
            String url="jdbc:mysql://localhost/bankmanagementsystem";
            String user="root";
            String pass="";
            Class.forName("com.mysql.jdbc.Driver");   
            c =DriverManager.getConnection(url,user,pass);    
            s =c.createStatement();                    
            
        }
        catch(Exception e)
        { 
            System.out.println(e);
        }  
    }  
}
