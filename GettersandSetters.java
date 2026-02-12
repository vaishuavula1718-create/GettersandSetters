package GettersandSetters;

public class GettersandSetters {
private int BankAcId;
private String BankAcName;
private double BankBalance;
//setters
public void setBankAcId(int BankAcId) {
	this.BankAcId=BankAcId;
}
public void setBankAcName(String BankAcName) {
	this.BankAcName=BankAcName;
}
public void setBankBalance(double BankBalance) {
	this.BankBalance=BankBalance;
}
//getters
public int getBankAcid() {
	return BankAcId;
}
public String getBankAcName() {
	return BankAcName;
}
public double getBankBalance() {
	return BankBalance;
}
public void deposit(int amount) {
	if(amount>0) {
		System.out.println("deposit money:"+amount);
	}
	else {
		System.out.println("insufficent balance");
	}
}
	public  void displaydetails() {
		System.out.println("BankAcId:"+BankAcId);
		System.out.println("BankAcName:"+BankAcName);
		System.out.println("BankBalance:"+BankBalance);
	}

}
package GettersandSetters;

public class Bankmain {

	public static void main(String[] args) {
		GettersandSetters acc=new GettersandSetters();
		acc.setBankAcId(122);
		acc.setBankAcName("varalakshmi");
		acc.setBankBalance(5000);
		acc.deposit(3000);
		acc.displaydetails();
		
	}

}
deposit money:3000
BankAcId:122
BankAcName:varalakshmi
BankBalance:5000.0
2 question
  package GettersandSetters;

public class employeedetails {
private int employeeid;
private String employeename;
private double employeesalary;
//setters
public void setemployeeid(int employeeid) {
	this.employeeid=employeeid;
}
public void setemployeename(String employeename) {
	this.employeename=employeename;
}
public void setemployeesalary(double employeesalary) {
	this.employeesalary=employeesalary;
}
//getters
public int getemployeeid() {
	return employeeid;
}
public String getemployeename() {
	return employeename;
}
public double getemployeesalary() {
	return employeesalary;
}
public void deposit(int money) {
	if(money>0) {
		System.out.println("depositmoneyt:"+money);
	}
	else {
		System.out.println("insufficent balance");
	}
}

	public void displaydetails() {
		System.out.println("employeeid:"+employeeid);
		System.out.println("employeename:"+employeename);
		System.out.println("employeesalary:"+employeesalary);

	}

}
package GettersandSetters;

public class employeemain {

	public static void main(String[] args) {
		employeedetails emp=new employeedetails();
		emp.setemployeeid(122);
		emp.setemployeename("varalakshmi");
		emp.setemployeesalary(30000);
		emp.deposit(4000);
		emp.displaydetails();

	}

}
depositmoneyt:4000
employeeid:122
employeename:varalakshmi
employeesalary:30000.0
