
public class Employee {

	private static int count;
	
	private static int id;
	private String name;
	protected double basicSalary;
	
	void showDetails() {
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.basicSalary);
	}
	public double calculateSalary() {
		
		return basicSalary;
	}
	public Employee(String name,double basicSalary) {
		id++;
		this.id=id;
		this.name=name;
		this.basicSalary=basicSalary;
	}
	public static int getId() {
		return id;
	}
	
}
