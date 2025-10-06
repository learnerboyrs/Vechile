package Payment;

import java.util.Scanner;

public class mainClass {
	public static void main(String [] args) {
		
		Scanner scan = new Scanner(System.in);
		
		Gpay gpay = new Gpay();
		PhonePay pp = new PhonePay();
		
		System.out.println("=====Enter the payment Option=====");
		System.out.println("1.GPay\n2.PhonePay");
		
		int choice = scan.nextInt();
		switch(choice) {
		case 1:
			System.out.println("=====Welcome to GPay=====");
			System.out.print("Enter your GPay ID : ");
			int getGpayId = scan.nextInt();
			
			if(getGpayId == gpay.getGpayID()) {
				System.out.print("Enter the password : ");
				int getGpayPassword = scan.nextInt();
				if(getGpayPassword == gpay.getGpayPassword()){
					System.out.println("correct");
					System.exit(0);
				}
				else {
					System.out.println("Incorrect Password");
					System.exit(0);
				}
			}
				else {
					System.out.println("GPay ID is InCorrect");
					System.exit(0);
				}
			
		case 2:
			System.out.println("=====Welcome to PhonePay=====");
			System.out.print("Enter the PhonePay ID : ");
			int getPhonePayId = scan.nextInt();
			
			if(getPhonePayId == pp.getPhonePayID() ) {
				System.out.print("Enter the PhonePay Password : ");
				int getPhonePayPassword = scan.nextInt();
				if(getPhonePayPassword == pp.getPhonePayPassword()) {
					System.out.println("correct");
				}
				else {
					System.out.println("Incorrect Password");
					System.exit(0);
				}
			}
			else {
				System.out.println("Incorrect PhonePay Id");
				System.exit(0);
			}
			
		}
		
		
	}

}
