package VechileRentalSystem;

import java.util.Scanner;

public class MainClass {
public static void main(String[] args) {

		
	Scanner scan = new Scanner(System.in);

	
	Vechile car1 = new Car("Hyundai i20", 2000 ,5);
	Vechile car2 = new Car("BMW",3000,4);
	Vechile car3 = new Car("Audi GT",500,2);
	
	Vechile bike1 = new Bike("Royal Enfield 350",1500,true);
	Vechile bike2 = new Bike("Splender 110",1200,true);
	Vechile bike3 = new Bike("TVS Jupter",1000,false);
	Vechile bike4 = new Bike("Honda Active",900,false);
	
	System.out.println("===== Welcome to Vechile Rental System=====");
	System.out.println("*****Choose a Vechile to rent*****");
	System.out.println("1.Car\n2.Bike");
	
	int choice = scan.nextInt();
	Vechile selectedVechile = null;
	
	switch(choice) {
	case 1:
		
		System.out.println("=====Choose the car=====");
		System.out.println("1.Hyundai\n2.BMW\n3.Audi GT");
		int carChoose = scan.nextInt();
		if(carChoose == 1) {
			selectedVechile = car1;
		}
		else if(carChoose == 2) {
			selectedVechile = car2;
		}
		else if(carChoose == 3) {
			selectedVechile = car3;
		}
		else {
			System.out.println("Invalic choice");
		}
		break;
	case 2:
		System.out.println("=====Enter the choise=====");
		System.out.println("1.Royal Enfield 350\n2.Splender 110\nTVS Jupiter\nHonda Active");
		int bikeChoose = scan.nextInt();
		if(bikeChoose == 1) {
			selectedVechile = bike1;
		}
		if(bikeChoose == 2) {
			selectedVechile = bike2;
		}
		if(bikeChoose == 3) {
			selectedVechile = bike3;
		}
		if(bikeChoose == 4) {
			selectedVechile = bike4;
		}
		else {
			System.out.println("Invalid choise");
		}
	break;
	default:
		System.out.println("Invalic choice!");
		System.exit(0);
		}
	
	System.out.print("Enter number of days you wanted to rent : ");
	int days = scan.nextInt();
	
	System.out.println("\n--- Vechile Details ---");
	selectedVechile.displayDetails();
	System.out.println("Total Rent for " + days + " days : RS " + selectedVechile.CalculateRent(days));
	System.out.println("----------Thanks for Renting the Vechile----------");
	scan.close();
	
}
}
 