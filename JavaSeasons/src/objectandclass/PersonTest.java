package objectandclass;

public class PersonTest {

	public static void main(String[] args) {

		Person p1=new Person();
		System.out.println(p1.name);
		System.out.println(p1.age);
		System.out.println(p1.ph);
		p1.greet();

		p1.name="shivaji";
		p1.age=10;
		p1.ph=9876543210L;

		System.out.println(p1.name);
		System.out.println(p1.age);
		System.out.println(p1.ph);
		p1.greet();
		
		Person obj1=Person.getPerson();
		obj1.name="lokesh";
		obj1.ph=9876544201L;
		System.out.println(obj1.name); 
		System.out.println(obj1.age);
		System.out.println(obj1.ph);
		obj1.greet();


	}

}
