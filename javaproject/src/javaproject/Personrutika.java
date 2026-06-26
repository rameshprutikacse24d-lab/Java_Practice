package javaproject;

public class Personrutika {


 String name;
  Personrutika(String n){
	  name= n;
  }
}
class Student extends Personrutika
{ 
	Student(String n,String course)
	{
		
		super(n);
		
		System.out.println("Name :"  + name);
		System.out.println("Course:"  +  course);
		}
}
public class  Demo{
	public static void main(String args[]) {
		Student s = new Student("Sohail", "java" );
		
	}
}