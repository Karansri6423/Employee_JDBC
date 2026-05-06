package employee_db;

public class employee {

	private int e_id;
	private String e_name;
	private String e_role;
	private double e_salary;

	public employee() {
		// TODO Auto-generated constructor stub
	}

	public employee(int e_id, String e_name, String e_role, double e_salary) {
		super();
		this.e_id = e_id;
		this.e_name = e_name;
		this.e_role = e_role;
		this.e_salary = e_salary;
	}

	public int getE_id() {
		return e_id;
	}

	public void setE_id(int e_id) {
		this.e_id = e_id;
	}

	public String getE_name() {
		return e_name;
	}

	public void setE_name(String e_name) {
		this.e_name = e_name;
	}

	public String getE_role() {
		return e_role;
	}

	public void setE_role(String e_role) {
		this.e_role = e_role;
	}

	public double getE_salary() {
		return e_salary;
	}

	public void setE_salary(double e_salary) {
		this.e_salary = e_salary;
	}

	@Override
	public String toString() {
		return "employee [e_id=" + e_id + ", e_name=" + e_name + ", e_role=" + e_role + ", e_salary=" + e_salary + "]";
	}

}
