class Employee1 {

public void DisplayEmployee1Details() {
	System.out.println("Employee1 id : 124");
	System.out.println("Employee1 name : Sneha");
	System.out.println("Employee1 address : pune");
	}
public void DisplayCompanyDetails() {
	System.out.println("Company name : TCS");
	System.out.println("Company address : pune");
	System.out.println("Company pincode : 216537");
	}

public static void main(String[] args) { 
	System.out.println("Employee & Company Details");
	Employee1 E1 = new Employee1();
	E1.DisplayEmployee1Details();
	E1.DisplayCompanyDetails();
   	}
}




