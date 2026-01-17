package Final;

public class ParkingSpot {
	private String spotNumber;
	private boolean isSpoted;
	private Vehicle vehicle;
	
	
	


	


	public ParkingSpot(String spotNumber) {
		super();
		this.spotNumber = spotNumber ;
		this.isSpoted = false;
		
		
	}
	
	





	public Vehicle getVehicle() {
		return vehicle;
	}







	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}







	public String getSpotNumber() {
		return spotNumber;
	}


	public void setSpotNumber(String spotNumber) {
		this.spotNumber = spotNumber;
	}


	public boolean isSpoted() {
		return isSpoted;
	}


	public void setIsfull(boolean isSpoted) {
		this.isSpoted = isSpoted;
		
	}
	public void spot() {
		isSpoted = true;
		
	}
	public void release() {
		
		
		isSpoted = false;
	}
	
	
	

}
