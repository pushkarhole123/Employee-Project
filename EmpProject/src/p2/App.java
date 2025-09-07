package p2;

import p1.Employee;
import p1.Person;

public class App{

	public static void main(String args[]){

		Person p1=new Person();
		p1.displayPerson();

		Person p2=new Person("Ramesh", 24);
		p2.displayPerson();

		Employee emp1=new Employee("Akash", 25);
		emp1.displayEmployee();

		Employee emp2=new Employee("Raj", 32, 27000);
		emp2.displayEmployee();

	}
}