package employee_db;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dbcon {
	
	public Connection getDbConnection()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/employee_db?createDatabaseIfNotExist=true";
			String user="root";
			String Pass="Karansri@6423";
			Connection con=DriverManager.getConnection(url, user, Pass);
			
			return con;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

}
