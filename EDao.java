package employee_db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EDao {

	Scanner sc=new Scanner(System.in);
	Dbcon d=new Dbcon();
	public boolean addEmployee() {
		
		try(Connection con=d.getDbConnection())
		{
			System.out.println("Enter the employee name: ");
			String name=sc.nextLine();
			System.out.println("Enter the role: ");
			String role=sc.nextLine();
			System.out.println("Enter Salary: ");
			double salary=sc.nextDouble();
			sc.nextLine();
			
			PreparedStatement ps=con.prepareStatement("INSERT INTO employee(e_name,e_role,e_salary) VALUES(?,?,?)");
			ps.setString(1, name);
			ps.setString(2, role);
			ps.setDouble(3, salary);
			
			int rows=ps.executeUpdate();
			if(rows>0)
			{
				return true;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}
	public List<employee> getAllEmployee() {
		List<employee>elist=new ArrayList<>();
		try(Connection con=d.getDbConnection())
		{
			
			PreparedStatement ps=con.prepareStatement("SELECT * FROM employee");
			ResultSet rs=ps.executeQuery();
			while(rs.next())
			{
				int id=rs.getInt("e_id");
				String name=rs.getString("e_name");
				String role=rs.getString("e_role");
				double salary=rs.getDouble("e_salary");
				
				employee e=new employee(id,name,role,salary);
				elist.add(e);
				return elist;
				
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return elist;
	}
	public boolean updateRoleByName() {
		try(Connection con=d.getDbConnection())
		{
			System.out.println("Enter the role to be updated: ");
			String role=sc.nextLine();
			System.out.println("Enter the name whose role needs to be updated: ");
			String name=sc.nextLine();
			PreparedStatement ps=con.prepareStatement("UPDATE employee SET e_role=? WHERE e_name=? ");
			ps.setString(1, role);
			ps.setString(2, name);
			int rows=ps.executeUpdate();
			if(rows>0)
			{
				return true;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}
	public boolean deleteEmployeeById() {
		try(Connection con=d.getDbConnection())
		{
			System.out.println("Enter the Employee ID: ");
			int id=sc.nextInt();
			sc.nextLine();
			PreparedStatement ps=con.prepareStatement("DELETE FROM employee WHERE e_id=?");
			ps.setInt(1, id);
			int row=ps.executeUpdate();
			if(row>0)
			{
				return true;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}

}
