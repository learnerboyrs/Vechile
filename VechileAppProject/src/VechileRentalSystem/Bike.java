package VechileRentalSystem;

public class Bike extends Vechile {
	private boolean hasGear;

	public Bike(String name,int rentPerDay,boolean hasGear) {
		super(name,rentPerDay);
		this.hasGear = hasGear;
		
	}
	
	public void displayDetails() {
		System.out.println("Bike : " + name + " Gear : " + (hasGear ? "Yes" : "No") + " Rent per Day : " + rentPerDay);
	}
}
