package employee_db;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Eservice {

	EDao d=null;
	Scanner sc=new Scanner(System.in);
	
	public Eservice() {
		d=new EDao();
	}
	public boolean addEmployee() {
		
		boolean result=d.addEmployee();
		if(result)
		{
			return true;
		}
		else
		{
			System.err.println("Something went wrong");
			System.out.println();
		}
		return false;
	}
	public List<employee> getAllEmployee() {
		List<employee>elist=d.getAllEmployee();
		List<employee>elis=new ArrayList<>();
		for(employee e:elist)
		{
			elis.add(e);
			
		}
		return elis;
	}
	public List<employee> getEmployeeByName() {
		List<employee> elist=d.getAllEmployee();
		List<employee>result=new ArrayList<>();
		System.out.println("Enter Employee name: ");
		String name=sc.nextLine();
		System.out.println();
		for(employee e:elist)
		{
			if(e.getE_name().equalsIgnoreCase(name))
			{
				result.add(e);
			}
		}
		return result;
	}
	public boolean updateRoleByName() {
		boolean result=d.updateRoleByName();
		if(result)
		{
			return true;
		}
		else
		{
			System.err.println("Something went wrong!!!");
			System.out.println();
		}
		return false;
	}
	public boolean deletEmployeeById() {
		boolean result=d.deleteEmployeeById();
		if(result)
		{
			return true;
		}
		return false;
	}

}
