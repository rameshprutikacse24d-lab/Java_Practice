package javaproject;


class grandfather{
	public void plot() {
		System.out.println("Cr");
	}
}
class father extends grandfather{
	public void car() {
		System.out.println("Skoda");
	}
}
public class Son extends father{
	public static void main(String[] args) {
		Son obj = new Son();
		obj.car();
		obj.plot();
	

	}
}
