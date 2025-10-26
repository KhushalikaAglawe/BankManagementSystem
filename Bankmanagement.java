import java.util.Scanner;

public class Bankmanagement {
	public static void main(String[] args) {
		int x=50;
		int ch=0;
		int ch1=0;
		int i=0;
		int ch2=0;
		int ch3=0;
		double transamt=0;
		String transfer="";
		String username1="";
		String passwrd1="";
		Scanner sc1=new Scanner(System.in);
		Bankmanage bankm[]=new Bankmanage[x];
		//Bankmanage bankm=new Bankmanage();
		
	   
		do{ System.out.println("WELCOME TO BANK ACCOUNT SYSTEM");
			bankm[i]=new Bankmanage();//OBJECT CREATED
			bankm[i].Menu();
			System.out.println("Enter your choise :");
			ch=Integer.parseInt(sc1.nextLine());
			System.out.println("\n");
			switch(ch){
			case 1:
				bankm[i].createact();
				do{
				bankm[i].seltype();
				
				System.out.println("Enter your account type :");
				ch1=Integer.parseInt(sc1.nextLine());
				switch(ch1){
				case 1:
					System.out.println("----SAVING ACCOUNT-----");
					bankm[i].login();
					System.out.println("account created successfully !!!\n\n");
					ch1=0;
					break;
				case 2:
					System.out.println("----CURRENT ACCOUNT-----");
					bankm[i].login();
					System.out.println("account created successfully !!!\n\n");
					ch1=0;
					break;
				case 3:
					System.out.println("Exit");
					ch1=0;
				default:
				System.out.println("DONE!!!!");
				break;
				}
				}while(ch1!=0);
				i++;
				break;
				
				
			case 2:
				System.out.println("----ACCOUNT LOGIN-----");
				System.out.println("USERNAME :");
				username1=sc1.nextLine();
				System.out.println("PASSWORD :");
				passwrd1=sc1.nextLine();
				for(int j=0;j<i;j++)
				{
					if(username1.equals(bankm[j].username) && passwrd1.equals(bankm[j].passwrd))
				    { do{
						
						bankm[j].entered();
						System.out.println("Enter your account type :");
						ch2=Integer.parseInt(sc1.nextLine());
						switch(ch2)
						{
						case 1:
						bankm[j].checkbal();
						break;
						case 2:
						bankm[j].depcash();
						
						break;
						case 3:
						bankm[j].withcash();
						
						break;
						case 4:
							System.out.println("enter the id you have to transfer in :");
							transfer=sc1.nextLine();
							if(transfer.equals(bankm[j].username))
							{
								System.out.println("Amount transfer :");
								transamt=Integer.parseInt(sc1.nextLine());
								bankm[j].actbal=bankm[j].actbal+transamt;
								System.out.println("Total amt you have :");
							}
							else
							{
								System.out.println("check id name");
							}
						break;
						case 5:
						bankm[j].info();
					
						break;
						
						
						case 6:
					    bankm[j].updateinfo();
					    System.out.println("Enter to update:");
						ch3=Integer.parseInt(sc1.nextLine());
						
						
						switch(ch3){
						case 1:
							bankm[j].upacttype();
							break;
						case 2:
							bankm[j].upusername();
							break;
						case 3:
							bankm[j].uppasswrd();
							break;
						case 4:
							bankm[j].upfirstname();
							break;
						case 5:
							bankm[j].uplastname();
							break;
						case 6:
							bankm[j].upmothername();
							break;
						case 7:
							bankm[j].upaddress();
							break;
						case 0:
							System.out.println("EXIT!!!!");
							break;
						}
						break;
						
						
					case 0:
					System.out.println("EXIT!!!!");
					break;
					
				    }}while(ch2!=0);
				}
					else{
						System.out.println("CHECK YOUR PASSWORD!!!");
					}
				}
				break;
				
				
			case 0:
				System.out.println("EXIT!!!!!");
				break;
			}
			
		}while(ch!=0);
}
}
