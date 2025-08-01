public class Car extends Vehicle {
	private int numDoors; // number of doors

	// Constructor
	public Car(String make, String model, int rentalRate, int numDoors) {
		super(make, model, rentalRate); // Calls the constructor of Vechicle
		this.numDoors = numDoors;
	}

	// Getter for numDoors
	public int getNumDoors() {
		return numDoors;
	}

	@Override
	public String toString() {
		return super.toString() + String.format("\nNumber of Doors: %d", numDoors);
	}
}