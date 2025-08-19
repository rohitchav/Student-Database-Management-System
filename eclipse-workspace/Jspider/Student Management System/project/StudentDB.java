package project;

public class StudentDB {
    private String user;
    private String password;
     
    private Student[] db = new Student[10];
    private boolean checkLogin;
    private int size; 
     
    public StudentDB() {
		
	}
     
    public StudentDB(String user,String password) {
		this.user = user;
		this.password = password;
		
		System.out.println("Database Created..!");
	}
    
    
    public boolean login(String username,String pass)
    {
    	if(this.user.equals(username) && this.password.equals(pass))
    	{
    		checkLogin = true;
    		System.out.println("Login Successfully..!");
    		return true;
    	}
    	System.out.println("Invalid Credentials..!");
    	return false;
    }
    
    public boolean addStudent(String name,int age,int year,String degree,String blood,char gender,int roll,int marks)
    {
    	if(checkLogin)
    	{
    		if(size<db.length*0.7)
    		{
    			db[size] = new Student(name,age,year,degree,blood,gender,roll,marks);
    			System.out.println(name+" Student Added..!");
    			size++;
    			return true;
    		}
    		else {
    			Student[] temp = new Student[db.length*2];
    			
    			for(int i=0;i<size;i++)
    			{
    				temp[i] = db[i];
    			}
    			db = temp;
    			db[size] = new 	Student(name,age,year,degree,blood,gender,roll,marks);
    			
    			size++;
    			System.out.println(name+" Student Added..!");
    			return true;
    		}
    	}
    	else {
    		System.out.println("Please Login..!");
    		return false;
    	}
    }
    
    public boolean addDistinctStudent(String name, int age, int year, String degree, String blood, char gender, int roll, int marks) {
        if (!checkLogin) {
            System.out.println("Please Login..!");
            return false;
        }

   
        for (int j = 0; j < size; j++) {
            if (db[j].getRoll() == roll) {
                System.out.println("Student with Roll " + roll + " Already Exists..!");
                return false;
            }
        }

        if (size >= db.length) {
            Student[] temp = new Student[db.length * 2];
            for (int i = 0; i < size; i++) {
                temp[i] = db[i];
            }
            db = temp;
        }

        db[size] = new Student(name, age, year, degree, blood, gender, roll, marks);
        size++;
        System.out.println(name + " Student Added..!");
        return true;
    }


    public void displayDB()
    {
    	if(checkLogin)
    	{
    		for(int i=0;i<size;i++)
    		{
    			System.out.println(db[i]);
    		}
    	}
    }
    
    public void sortByRoll()
    {
    	if(checkLogin)
    	{
    		for(int i=0;i<size-1;i++)
    		{
    			for(int j=0;j<size-1-i;j++)
    			{
    				if(db[j].getRoll() > db[j+1].getRoll())
    				{
    					Student temp = db[j];
    					db[j] = db[j+1];
    					db[j+1] = temp;
    				}
    			}
    		}
    	}else {
    		System.out.println("Please Login..!");
    	}
    }
    
    public void sortByName()
    {
    	if(checkLogin)
    	{
    		for(int i=0;i<size-1;i++)
    		{
    			for(int j=0;j<size-1-i;j++)
    			{
    				if(db[j].getName().compareTo(db[j+1].getName())>0)
    				{
    					Student temp = db[j];
    					db[j] = db[j+1];
    					db[j+1] = temp;
    				}
    			}
    		}
    	}
    	else {
    		System.out.println("Please Login");
    	}
    }
    
    public void sortByMarks()
    {
    	if(checkLogin)
    	{
    		for(int i=0;i<size-1;i++)
    		{
    			for(int j=0;j<size-1-i;j++)
    			{
    				if(db[j].getMarks()>db[j+1].getMarks())
    				{
    					Student temp = db[j];
    					db[j] = db[j+1];
    					db[j+1] = temp;
    				}
    			}
    		}
    	}
    	else {
    		System.out.println("Please Login..!");
    	}
    }
    
    public void searchName(String name)
    {
    	if(checkLogin)
    	{
    		for(int i=0;i<size;i++)
        	{
        		if(db[i].getName().equalsIgnoreCase(name))
        		{
        			System.out.println(name+" is present in database");
        			break;
        		}
        		
        	}
        	System.out.println(name+" is not present in database");
    	}else {
    		System.out.println("Please Login");
    	}
    }
    
    public void removeByName(String name)
    {
    	if(checkLogin)
    	{
    		int i=0;
    		for(i=0;i<size;i++)
    		{
    			if(db[i].getName().equals(name))
    			{
    				break;
    			}
    		}
    		if(i<size)
    		{
	    		Student[] temp = new Student[db.length-1];
	    		for(int j=0;j<size;j++)
	    		{
	    			if(j<i)
	    			{
	    				temp[j] = db[j];
	    			}
	    			else if(j>i)
	    			{
	    				temp[j-1] = db[j];
	    			}
	    		}
	    		size--;
	    		db=temp;
	    		
	    		System.out.println(name+" is removed from database");
    		}
    		else {
    			System.out.println("Student Not Found");
    		}
    	}
    	else {
    		System.out.println("Please Login");
    	}
    }
    
    public void removeByRoll(int roll)
    {
    	if(checkLogin)
    	{
    		    for (int i = 0; i < size; i++) {
    		        if (db[i].getRoll() == roll) {
    		            for (int j = i; j < size - 1; j++) {
    		                db[j] = db[j + 1];
    		            }
    		            db[--size] = null;
    		            System.out.println("Student with Roll " + roll + " removed.");
    		            return;
    		        }
    		    System.out.println("Record Not Found.");
    		}

    	
    	}
    	else {
    		System.out.println("Please Login");
    	}
    }
    
    public void updateName(String oldName , String newName)
    {
    	if(checkLogin)
    	{
    		int i=0;
    		for(i=0;i<size;i++)
    		{
    			if(db[i].getName().equalsIgnoreCase(oldName))
    			{
    				db[i].setName(newName);
    				break;
    			}
    		}
    	}
    }
    public void updateName(int roll , String newName)
    {
    	if(checkLogin)
    	{
    		int i=0;
    		for(i=0;i<size;i++)
    		{
    			if(db[i].getRoll()==roll)
    			{
    				db[i].setName(newName);
    				break;
    			}
    		}
    	}
    }
    
    public void getTopper()
    {
    	if(checkLogin)
    	{
    		int max = Integer.MIN_VALUE;
        	
        	for(int i=0;i<size;i++)
        	{
        		if(db[i].getMarks()>max)
        		{
        			max = db[i].getMarks();
        		}
        	}
        	for(int i=0;i<size;i++)
    		{
    			if(db[i].getMarks()==max)
    			{
    				System.out.println(db[i].getName()+" is topper of the class");
    				break;
    			}
    		}
    	}	
    	
    }
    
    public void getSecondTopper()
    {
    	if(checkLogin)
    	{
    		int max = Integer.MIN_VALUE;
    		int secMax = Integer.MIN_VALUE;
        	
        	for(int i=0;i<size;i++)
        	{
	        		if(db[i].getMarks()>max)
	        		{
	        			secMax = max;
	        			max = db[i].getMarks();
	        		}else if(db[i].getMarks()>secMax && max!=secMax)
	        		{
	        			secMax = db[i].getMarks();
	        		}
        	}
        	
        	for(int i=0;i<size;i++)
    		{
    			if(db[i].getMarks()==secMax)
    			{
    				System.out.println(db[i].getName()+" is 2nd topper of the class");
    				break;
    			}
    		}
    	}
    }

    	
    
    
    public void searchByMarks(int marks)
    {
    	if(checkLogin)
    	{
    		int i=0;
    		for(i=0;i<size;i++)
    		{
    			if(db[i].getMarks()==marks)
    			{
    				System.out.println(db[i].getName()+" has "+marks+" marks.");
    				break;
    			}
    		}
    	}
    }
    
    public void toCheckPassStudent()
    {
    	for(int i=0;i<size;i++)
    	{
    		if(db[i].getMarks()>=35)
    		{
    			System.out.println(db[i].getName()+" student is passed..!");
    		}
    	}
    }
    
    public void toAddStudent(Student newStudent)
    {
    	if(checkLogin)
    	{
	    		for(int i=0;i<size-1;i++)
	    		{
	    			for(int j=0;j<size-1-i;j++)
	    			{
	    				if(db[j].getMarks()>db[j+1].getMarks())
	    				{
	    					Student temp = db[j];
	    					db[j] = db[j+1];
	    					db[j+1] = temp;
	    				}
	    			}
	    		}
	    		
	    		Student[] temp = new Student[db.length+1];
	    		int k=0;
	    		boolean inserted = false;
	    		for(int i=0;i<size;i++)
	    		{
	    			
	    				if(!inserted && newStudent.getRoll()<db[i].getRoll())
		    			{
		    				temp[k++] = newStudent;
		    				inserted= true;
		    				System.out.println("Inserted");
		    			}
	    				temp[k++]=db[i];
	    				
	    		}
	    		if(!inserted)
	    		{
	    			temp[k] = newStudent;
	    			System.out.println("Inserted");
	    		}
	            db = temp;
	            size++;
	    	
    	}
        	
    }

    public Student returnStudent(int marks)
    {
    	for(int i=0;i<size;i++)
    	{
    		if(db[i].getMarks()==marks)
    		{
    			return db[i];
    		}
    	}
    	return null;
    }
}
