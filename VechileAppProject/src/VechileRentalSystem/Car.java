package VechileRentalSystem;

public class Car extends Vechile {
	private int seats;

	public Car(String name, int rentPerDay, int seats) {
		super(name, rentPerDay);
		this.seats = seats;
	}
	
	@Override
     public void displayDetails() {
	System.out.println("Car : "+ name + " Seats : " + seats + " Rent per Day : " + rentPerDay);
}
}
