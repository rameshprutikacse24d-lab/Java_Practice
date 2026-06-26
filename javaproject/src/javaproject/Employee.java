package javaproject;
public class Employee{
    private int employeeId;
    private String employeeName;
    private double salary;

    public void setEmployeeId(int id) {
        employeeId = id;
    }

    public void setEmployeeName(String name) {
        employeeName = name;
    }

    public void setSalary(double sal) {
        salary = sal;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }


public class  Main{
    public static void main(String[] args) {
        Employee e = new Employee();

        e.setEmployeeId(101);
        e.setEmployeeName("Rutika");
        e.setSalary(25000);

        System.out.println(e.getEmployeeId());
        System.out.println(e.getEmployeeName());
        System.out.println(e.getSalary());
    }
}