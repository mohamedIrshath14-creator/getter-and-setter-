import java.io.*;

class student{
	private int rollno;
	private String name;
	private int mark;

	public void setRollno(int rollno){
		this.rollno=rollno;
		
	}
	public void setName(String name){
		this.name=name;
		
	}
	public void setMark(int grade){
		mark=grade;
	}
	
	public int getRollno(){
		return rollno;

	}
	public String getName(){
		return name;
	}
	public int getMark(){
		
		return mark;
	}
	public void displaydetails(){
		System.out.println("Student Roll No:"+getRollno());
		System.out.println("Student Name :"+getName());
		System.out.println("Student Mark :"+getMark());
	}
}

class main{
	public static void main (String []args){
		student s=new student();

		s.setRollno(065);
		s.setName("irshath");
		s.setMark(89);
		
		s.displaydetails();
	}
}
