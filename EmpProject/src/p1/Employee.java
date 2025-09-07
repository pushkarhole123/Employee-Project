package p1;

public class Employee extends Person{

	private double salary;

	public Employee(String name, int age){
		super(name,age);
	}

	public Employee(String name, int age, double salary){
		super(name,age);
		this.salary=salary;
	}

	public void setSalary(double salary){ this.salary=salary; }
	public double getSalary(){ return salary; }

	public void displayEmployee(){
		super.displayPerson();
		System.out.println("Salary: "+ salary);
	}
}