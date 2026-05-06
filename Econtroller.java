package employee_db;

import java.util.List;

public class Econtroller {

	Eservice s=null;
	public Econtroller() {
		s=new Eservice();
	}
	
	public void addEmployee() {
		
		boolean result=s.addEmployee();
		if(result)
		{
			System.out.println("INSERTED SUCCESSFULLLY");
			System.out.println();
		}
		
		
	}

	public List<employee>  getAllEmployee() {
		
		List<employee> elist=s.getAllEmployee();
		for(employee e:elist)
		{
			System.out.println(e);
			System.out.println();
		}
		return elist;
		
	}

	public List<employee> getEmployeeByName() {
		
		List<employee>elist=s.getEmployeeByName();
		for(employee e: elist)
		{
			System.out.println(e);
			System.out.println();
		}
		return elist;
	}

	public void updateRoleByName() {
		boolean result=s.updateRoleByName();
		if(result)
		{
			System.out.println("UPDATED SUCCESSFULLY");
			System.out.println();
		}
		
	}

	public void deleteEmployeeByID() {
		boolean result=s.deletEmployeeById();
		if(result)
		{
			System.out.println("DELETED SUCCESSFULLY");
			System.out.println();
		}
		
	}

}
