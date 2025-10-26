import java.util.Scanner;

public class Bankmanage {
	String fname="";
	String lname="";
	String mname="";
	String address="";
	String username="";
	String passwrd="";
	double dep;
	double withdraw;
	double transact;
	double actbal;
	String upusername="";
	String upaddress="";
	String upmname="";
	String uplname="";
	String upfname="";
	String uppasswrd="";
	String username1="";
	String passwrd1="";
	Scanner sc=new Scanner(System.in);
void Menu(){
	System.out.println("1)CREATE NEW ACCOUNT ");
	System.out.println("2)LOGIN");
	System.out.println("0)EXIT \n");
}
void createact(){
	System.out.println("------CREATE NEW ACCOUNT-------");
	System.out.println("Enter FIRST NAME : ");
	fname=sc.nextLine();
	System.out.println("Enter LAST NAME : ");
	lname=sc.nextLine();
	System.out.println("Enter MOTHER NAME : ");
	mname=sc.nextLine();
	System.out.println("Enter ADDRESS : ");
	address=sc.nextLine();
	System.out.println("DONE!! \n\n");
	
}
void seltype(){
	System.out.println("SELECT ACCOUNT TYPE: ");
	System.out.println("1)Saving Account ");
	System.out.println("2)Current Account ");
	System.out.println("0)Back to main menu ");
}
void login(){
	System.out.println("USERNAME :");
	username=sc.nextLine();
	System.out.println("PASSWORD :");
	passwrd=sc.nextLine();
}
void entered(){
	System.out.println("login successfully!!!!\n\n");
	System.out.println("Welcome "+username+" !!!");
	System.out.println("1)CHECK BALANCE ");
	System.out.println("2)DEPOSITE CASH ");
	System.out.println("3)WITHDRAWAL CASH ");
	System.out.println("4)TRANSFER MONEY ");
	System.out.println("5)ACCOUNT INFO ");
	System.out.println("6)UPDATE INFO ");
	System.out.println("0)EXIT ");
}
void checkbal(){
	System.out.println("-----BALANCE DASHBOARD----");
	System.out.println("s.no  Transaction Amount ");
	System.out.println("1)\tDeposit  "+dep);
	System.out.println("2)\tWithdrawal  "+withdraw);
	System.out.println("3)\tTransact to xyz  "+transact);
	System.out.println("--------------------------");
	System.out.println("ACCOUNT BALANCE "+actbal);
	System.out.println("DONE  !!!");
}
void depcash(){
	System.out.println("-----DEPOSITE CASH----");
	System.out.println("Current balance :"+actbal);
	System.out.println("ENTER DEPOSIT AMOUNT :");
	dep=sc.nextDouble();
}
void withcash(){
	System.out.println("-----WITHDRAW CASH----");
	System.out.println("Current balance :"+actbal);
	System.out.println("ENTER WITHDRAW AMOUNT :");
	withdraw=sc.nextDouble();
}
void transfer(){
	System.out.println("-----TRANSFER CASH----");
	System.out.println("Current balance :"+actbal);
}
void info(){
	System.out.println("USERNAME :"+username);
	System.out.println("PASSWORD :"+passwrd);
	System.out.println("FIRST NAME : "+fname);
	System.out.println("LAST NAME : "+lname);
	System.out.println("MOTHER NAME : "+address);
	System.out.println("ADDRESS : "+address);
}
void updateinfo(){
	System.out.println("-----UPDATE INFO----");
	System.out.println("1)Account Type ");
	System.out.println("2)Username ");
	System.out.println("3)Passwrd ");
	System.out.println("4)First name ");
	System.out.println("5)Last name  ");
	System.out.println("6)Mother name ");
	System.out.println("7)Address ");
	System.out.println("0)Exit");
}
void upacttype(){
	System.out.println("-----UPDATE ACCOUNT TYPE----");
	System.out.println("TYPE OF ACCOUNT NOW :");
	System.out.println("CHANGE TOO ");
}
void upusername(){
	System.out.println("-----UPDATE USERNAME----");
	System.out.println("USERANME NOW :"+username);
	System.out.println("CHANGE TOO "+upusername);
}
void uppasswrd(){
	System.out.println("-----UPDATE PASSWORD----");
	System.out.println("PASSWORD NOW :"+passwrd);
	System.out.println("CHANGE TOO "+uppasswrd);
}
void upfirstname(){
	System.out.println("-----UPDATE FIRSTNAME----");
	System.out.println("FIRSTNAME NOW :"+fname);
	System.out.println("CHANGE TOO "+upfname);
}
void uplastname(){
	System.out.println("-----UPDATE LAST NAME----");
	System.out.println("LAST NOW :"+lname);
	System.out.println("CHANGE TOO "+uplname);
}
void upmothername(){
	System.out.println("-----UPDATE LAST NAME----");
	System.out.println("LAST NOW :"+mname);
	System.out.println("CHANGE TOO "+upmname);
}
void upaddress(){
	System.out.println("-----UPDATE Adress----");
	System.out.println("ADRESS NOW :"+address);
	System.out.println("CHANGE TOO "+upaddress);
}

}
