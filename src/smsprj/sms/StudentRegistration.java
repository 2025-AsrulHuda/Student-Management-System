package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class StudentRegistration {
	
	static private HashMap<Integer, Student> sms=new HashMap<Integer, Student>();
	Scanner sc =new Scanner(System.in);
	
	void addStudent() 
	{
	
	System.out.println("Enter Student details: ");
	System.out.println("Enter Student id: ");
	int id=sc.nextInt();
	System.out.println("Enter Student Name: ");
	String name=sc.next();
	System.out.println("Enter Student USN: ");
	String usn=sc.next();
	System.out.println("Enter Student Sem");
	String sem=sc.next();
	System.out.println("Enter Student Email: ");
	String email=sc.next();
	System.out.println("Enter Student contact: ");
	Long contact=sc.nextLong();
	System.out.println("Enter Department Details: ");
	System.out.println("Enter Department Id: ");
	int deId=sc.nextInt();
	System.out.println("Enter Department Name: ");
	String deptName=sc.next();
	Dept dpt=new Dept(id, deptName);
	Student std=new Student(id, name, usn, id, email, deId, dpt);
	if(!sms.containsKey(id))
	sms.put(id, std);
	else
		System.out.println("Student Already Registered");
		
}
	void removestudent(int stdId)
	{
		
		if(sms.containsKey(stdId))
		{
			sms.remove(stdId);
		}
		else
			System.out.println("No Student By that Id");
	}
	Student searchStd(int stdId)
	{
		return sms.get(stdId);
	}
	void printStd()
	{
		System.out.println(sms);
		
	}
	List<Student> searchByDept(String dept)
	{
		List<Student> l=new ArrayList<Student>();
		for(Student st:sms.values())
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept))
			l.add(st);
		}
		return l;
	}
	
	public static void main(String[] args) {
		StudentRegistration s=new StudentRegistration();
		Scanner in=new Scanner(System.in);
		while(true)
		{
			 System.out.println("\n1 Add Student");
			 System.out.println("\n2 Remove  Student by Id");
			 System.out.println("\n3 Search Student by Id");
			 System.out.println("\n4 print Students");
			 System.out.println("\n5 Exit");
			 System.out.println("\n62 Enter your choice");
			 int ch=in.nextInt();
			 in.nextLine();
			 switch(ch)
			 {
			 case 1:
				 {
				 s.addStudent();
				 break;
				 }
			 case 2:
			 {   
				 System.out.println("Enter the student id");
			     int id=in.nextInt();
			     s.removestudent(id);
			     break;
			 }
			 case 3:
			 {
				 System.out.println("Enter the Student Id to be search");
				 int id=in.nextInt();
				 Student std=s.searchStd(id);
				 if(std!=null) 
				 {
					 System.out.println(std);
				 }
				 else
					 System.out.println("no student found");
				 break;
			 }
			 case 4:
			 {
				 s.printStd();
				 break;
			 }
			 
			 case 5:
			 {
				 System.out.println("Enter the Branch: ");
				 String deptname=in.next();
				 List<Student> std=s.searchBranch(deptname);
				 
				 if(std!=null)
				 {
					 for(Student std1:std) {
						 System.out.println(std1);
						 
					 }
					 
				 }
				 else
				 {
					 System.out.println("No Branch found");
				 }
				 break;
			 }
			 
			 case 6:
			 {
				 System.out.println("Do you want to exit Yes?");
				 System.exit(0);
				 break;	 
			 }
	         }
	     }
     }
	private List<Student> searchBranch(String deptname) {
		// TODO Auto-generated method stub
		return null;
	}	
}
