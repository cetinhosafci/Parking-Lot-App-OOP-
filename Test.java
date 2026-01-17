package Final;

public class Test {
	// We used this class to test our code while writing. Not important for the project.  

	

	public static void main(String[] args) {
		Car car = new Car("10BC");
		Motorcycle motorcycle = new Motorcycle ("34abc");
		
		ParkingLots parking = new ParkingLots();
		parking.parkVehicle(car);
		System.out.println(parking.getCarAvaliableStops());
		parking.parkVehicle(motorcycle);
		System.out.println(parking.listParkedVehicles());
		
		parking.exitVehicle("10BC");
		System.out.println(parking.listParkedVehicles());
		
		System.out.println(parking.getCarAvaliableStops());

		
		
		
		
		
		
	
		
		
	
		
		

	}

}
