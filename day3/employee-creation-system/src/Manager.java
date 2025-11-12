
public class Manager extends Employee{

	int incentives;
	public Manager(String name, double basicSalary,int incentives) {
		super(name, basicSalary);
		this.incentives=incentives;
	}
	
	@Override
	public double calculateSalary() {
		
		this.incentives=incentives;
		return basicSalary+this.incentives;
	}
	
	@Override
	void showDetails() {
		
		System.out.println(this.basicSalary);
		System.out.println(calculateSalary());
	}

}
