package employee_db;

import java.util.Scanner;

public class Usersystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Econtroller e=new Econtroller();
		
		while(true)
		{
			System.out.println("-----Employee Management-----");
			System.out.println("1.Add Employee ");
			System.out.println("2.get All Employee");
			System.out.println("3.get Employee By Name");
			System.out.println("4.Upadate Role By name");
			System.out.println("5.Delete Employee By ID");
			System.out.println("Enter your choice: ");
			int choice=sc.nextInt();
			switch(choice)
			{
			case 1: e.addEmployee();
					break;
			case 2: e.getAllEmployee();
					break;
			case 3:e.getEmployeeByName();
					break;
			case 4:e.updateRoleByName();
					break;
			case 5:e.deleteEmployeeByID();
					break;
			}
		}
		

	}

}
