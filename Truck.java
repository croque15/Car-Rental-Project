public class Truck extends Vehicle {
	private double cargoCapacity;

	// Constructor
	public Truck(String model, String make, int rentalRate, double cargoCapacity) {
		super(make, model, rentalRate);
		this.cargoCapacity = cargoCapacity;
	}

	// Getter
	public double getcargoCapacity() {
		return cargoCapacity;
	}

	@Override
	public String toString() {
		return super.toString() + String.format("\nCargo Capacity: %.2f tons", cargoCapacity);
	}
}