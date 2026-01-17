package Final;


public abstract class Vehicle {
	private String licansePlateNumber;

	public Vehicle(String licansePlateNumber) {
		super();
		this.licansePlateNumber = licansePlateNumber;
	}

	public String getLicansePlateNumber() {
		return licansePlateNumber;
	}

	public void setLicansePlateNumber(String licansePlateNumber) {
		this.licansePlateNumber = licansePlateNumber;
	}
	
}
   