package ts;

public class Student {
	//global variables
	String stdname;
	int stdid;
	static String collegename;		
	public static void main(String[] args)
	{
		Student s1 = new Student();
		collegename="GPREC";
		s1.stdid=101;
		s1.stdname="xyz";
		System.out.println(s1.collegename);
		System.out.println(s1.stdid);
		System.out.println(s1.stdname);
	}
}
