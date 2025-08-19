package project;

import java.util.Arrays;
import java.util.Scanner;

public class StudentDriver {
	static 	Scanner sc = new Scanner(System.in);
	
	public static void systemBody(StudentDB db)
	{
		System.out.println("******************************");
		System.out.println("****WELCOME TO MY DATABASE****");
		System.out.println();
		while(true)
		{
			System.out.println("---------------------------------");
			System.out.println("1.Add Student \n2.Displaye DB \n3.Sort By Roll \n4.Sort By Name \n5.Sort By Marks \n6.Remove By Roll \n7.Update By Name \n8.Get Topper \n9.Get Second Topper \n10.Add New Student \n11.To Check Pass \n12.Return Student By Marks \n13.Exit");
			System.out.println("---------------------------------");
			System.out.println("Enter Choice: ");
			int ch = sc.nextInt();
			switch(ch)
			{
			case 1:
			    sc.nextLine(); 

			    System.out.print("Name: ");
			    String name = sc.nextLine();

			    System.out.print("Age: ");
			    int age = sc.nextInt();

			    System.out.print("Year: ");
			    int year = sc.nextInt();
			    sc.nextLine(); 

			    System.out.print("Degree: ");
			    String course = sc.nextLine();

			    System.out.print("Blood Group: ");
			    String blood = sc.next();

			    System.out.print("Gender (M/F): ");
			    char c = sc.next().charAt(0);

			    System.out.print("Roll: ");
			    int roll = sc.nextInt();

			    System.out.print("Marks: ");
			    int marks = sc.nextInt();

			    db.addStudent(name, age, year, course, blood, c, roll, marks);
			    System.out.println("Data Inserted Into DB..!");
			    break;
 
		      case 2:					
				    db.displayDB();
					break;
					
		      case 3:
		    	    db.sortByRoll();
		    	    break;
		      case 4:
		    	    db.sortByName();
		    	    break;
		      case 5:
		    	   db.sortByMarks();
		    	   break;
		      case 6:
		    	   System.out.print("Enter Roll No: ");
		    	   int rollNo = sc.nextInt();
		    	   db.removeByRoll(rollNo);
		    	   break;
		      case 7:
		    	  sc.nextLine();  
		    	  System.out.println("Enter Name: ");  
		    	  String nameToDelete = sc.nextLine();
		    	  db.removeByName(nameToDelete);

		    	  break;
		      case 8:
		    	  db.getTopper();
		    	  break;
		      case 9:
		    	  db.getSecondTopper();
		    	  break;
		      case 10:
		    	  System.out.println("Confusion...!");
		    	  //db.toAddStudent();
		    	  break;
		      case 11:
		    	  db.toCheckPassStudent();
		    	  break;
		      case 12:
		    	  System.out.print("Enter Marks: ");
		    	  int mark =sc.nextInt();
		    	  System.out.println(db.returnStudent(mark));
		    	  break;
			  case 13:
				  System.out.println("Thanks For Using My Database..!");
				  System.exit(0);
			}	
			
		}
	}

	public static void main(String[] args) {
		StudentDB db = new StudentDB("Rohit","123");
		
		System.out.print("Enter UserName: ");
		String userName = sc.nextLine();
		
		System.out.print("Enter Password: ");
		String pass = sc.nextLine();
		
		if(db.login(userName, pass))
		{
			systemBody(db);
		}
		
		

	} 

}











//db.addStudent("Rohit", 23, 4, "BTech", "AB+", 'M', 15, 94);
//db.addStudent("Anuj", 21, 3, "BTech", "B+", 'M', 10, 34);
//db.addStudent("Abhi", 24, 4, "BTech", "O+", 'M', 21, 88);
//db.addStudent("Niranjan", 21, 3, "BTech", "B+", 'M', 10, 89);
//db.addDistinctStudent("Niranjan", 21, 3, "BTech", "B+", 'M', 10, 89);
//db.displayDB();

//db.sortByRoll();

//db.displayDB();

//db.sortByName();

//db.sortByMarks();
//db.displayDB();

//db.displayDB();
//db.removeByRoll(21);

//db.updateName("abhi", "Patil");
//db.updateName(10, "Tejas");
//db.displayDB();

//db.getTopper();
//db.getSecondTopper();

//db.toAddStudent(new Student("Tejas", 23,3, "BE", "A+", 'M', 11, 89));
//db.displayDB();
//db.toCheckPassStudent();

//System.out.println(db.returnStudent(90));
