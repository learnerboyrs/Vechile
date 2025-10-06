package VechileApp;

public class MainClass {
	public static void main(String[] args) {
		
	SUV s = new SUV("fortinure",false);
	s.move(50, 0);
	
	s.accelerate(20);
	
	s.accelerate(-70);
}
}