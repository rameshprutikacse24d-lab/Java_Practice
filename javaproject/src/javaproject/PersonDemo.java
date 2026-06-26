package javaproject;

public class PersonDemo {


		 String name;
		 PersonDemo(String n)
		 {
			  name= n;
		  }
		}
		class Student extends PersonDemo 
		{ 
			Student(String n,String course)
			{
				
				super(n);
				
				System.out.println("Name :"  + name);
				System.out.println("Course:"  +  course);
				}
		}
		public class StudentDemo
			public static void main(String args[]) {
				Student s1 = new Student("Sohail", "Java" );
				Student s1 = new Student("Ali", "Python" );
				
			}
		

