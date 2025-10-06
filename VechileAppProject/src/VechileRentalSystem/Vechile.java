package VechileRentalSystem;

public abstract class Vechile {

	protected String name;
	protected int rentPerDay;
	
	public Vechile(String name,int rentPerDay) {
		this.name = name;
		this.rentPerDay = rentPerDay;
	}
	
	public abstract void displayDetails();
	
	public double CalculateRent(int days) {
		return rentPerDay*days;
	}
}
