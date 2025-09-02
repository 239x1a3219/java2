package ts;

public class Method {
	//method is static so no need create object in main method
	static void display()
	{
		System.out.println("java");
		System.out.println("sql");
		System.out.println("python");
	}
	public static void main(String[] args)
	{
		//directly call method name
		display();
		display();
		display();
	}
}
