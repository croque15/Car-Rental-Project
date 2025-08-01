public class Motorcycle extends Vehicle {
	private boolean hasSidecar;

	// Constructor
	public Motorcycle(String model, String make, int rentalRate, boolean hasSidecar) {
		super(make, model, rentalRate);
		this.hasSidecar = hasSidecar;
	}

	public boolean gethasSidecar() {
		return hasSidecar;
	}

	@Override
	public String toString() {
		return super.toString() + String.format("\nHas Sidecar: %b", hasSidecar);
	}
}