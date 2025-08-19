package project;

public class Student {
    private String name;
    private int age;
    private int year;
    private String degree;
    final String college = "MIT";
    private String blood;
    private char gender;
    private int roll;
    private int marks;
    
    public Student() {
		// TODO Auto-generated constructor stub
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getBlood() {
		return blood;
	}

	public void setBlood(String blood) {
		this.blood = blood;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public Student(String name, int age, int year, String degree, String blood, char gender, int roll, int marks) {
		this.name = name;
		this.age = age;
		this.year = year;
		this.degree = degree;
		this.blood = blood;
		this.gender = gender;
		this.roll = roll;
		this.marks = marks;
	}
    
	public void displayStudent()
	{
		System.out.println("Name: "+this.name);
		System.out.println("Age: "+this.age);
		System.out.println("Year: "+this.year);
		System.out.println("Degree: "+this.degree);
		System.out.println("Blood: "+this.blood);
		System.out.println("Gender: "+this.gender);
		System.out.println("Roll: "+this.roll);
		System.out.println("Marks: "+this.marks);
	}
    
	public String toString()
    {
    	return "[ Name: "+name+", Age: "+age+", Year: "+year+", Degree: "+degree+", Blood: "+blood+", Gender: "+gender+", Roll: "+roll+", Marks: "+marks+"]";
    }
    
}
