public class Vehicle {
	private String make; // Manufacturer of the vehicle
	private String model; // Model of the vehicle
	private int rentalRate; // Daily rental rate 

	// Constructor

	public Vehicle(String make, String model, int rentalRate) {
		this.make = make;
		this.model = model;
		this.rentalRate = rentalRate;
	}

	// Getter for make
	public String getMake() {
		return make;
	}

	// Getter for model
	public String getModel() {
		return model;
	}

	// Getter for rentalRate
	public int getrentalRate() {
		return rentalRate;
	}

	// String for the vehicle
	@Override
	public String toString() {
		return String.format("Make: %s\nModel: %s\nRental Rate: $%d per day", make, model, rentalRate);
	}
}