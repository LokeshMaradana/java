package objectandclass;

public class Person {

	String name;
	int age ;
	Long ph;
	
	public void greet()
	{
		System.out.println("Hi "+name+"..Good Evening ..How are you today ??");
	}
	
	public static Person getPerson()
	{
		Person obj=new Person();
		return obj;
		
	}

}
	
	
	




