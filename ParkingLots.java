package Final;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParkingLots {
	private ArrayList<ParkingSpot> carSpots = new ArrayList<>();
	private ArrayList<ParkingSpot> electricCarSpots = new ArrayList<>();
	private ArrayList<ParkingSpot> motorcycleSpots = new ArrayList<>();
	private ArrayList<Vehicle> parkedVehicles = new ArrayList<>();
	
	
	
	public ParkingLots() {
        for (int i = 1; i <= 200; i++) {
            carSpots.add(new ParkingSpot("P" + String.format("%03d", i)));
        }
        for (int i = 1; i <= 10; i++) {
            electricCarSpots.add(new ParkingSpot("E" + String.format("%03d", i)));
        }
        for (int i = 1; i <= 50; i++) {
            motorcycleSpots.add(new ParkingSpot("M" + String.format("%03d", i)));
        }
    }

	
	
	public ParkingSpot parkVehicle(Vehicle vehicle) {
        vehicle.setLicansePlateNumber(vehicle.getLicansePlateNumber().toUpperCase());
        ArrayList<ParkingSpot> spotList;
        if (vehicle instanceof ElectricCar) {
            spotList = electricCarSpots;
        } else if (vehicle instanceof Car) {
            spotList = carSpots;
        } else if (vehicle instanceof Motorcycle) {
            spotList = motorcycleSpots;
        } else {
            return null;
        }

        Random random = new Random();

        while (0 <= spotList.size()) {
            int randomIndex = random.nextInt(spotList.size());

            ParkingSpot spot = spotList.get(randomIndex);
            if (!spot.isSpoted()) {
                spot.spot();
                spot.setVehicle(vehicle);
                parkedVehicles.add(vehicle);
                spot.setVehicle(vehicle);
                // System.out.println("Parked Vehicle: " + vehicle.getLicansePlateNumber() + " at Spot: " + spot.getSpotNumber());

                return spot;
            }


        }
        return null;
    }
 
	    
	
         
             
             
            
	        

	        
	 
	 
	 
	 
	 
	 
	 public String exitVehicle(String licensePlate) {
		 ; 
	        for (Vehicle vehicle : parkedVehicles) {
	            if (vehicle.getLicansePlateNumber().equals(licensePlate.toUpperCase())) {
	            	parkedVehicles.remove(vehicle);
	                //parkedVehicles.remove(vehicle);
	                
	               
	   
	            
	            
	                ;
	                ArrayList<ParkingSpot> spotList;
	                if (vehicle instanceof ElectricCar) {
	    	            spotList = electricCarSpots;
	                } else if (vehicle instanceof Car) {
	    	            spotList = carSpots;

	                } else if (vehicle instanceof Motorcycle) {
	                    spotList = motorcycleSpots;
	                } else {
	                    return "Invalid vehicle type";
	                }

	                for (ParkingSpot spot : spotList) {
	                    if (spot.isSpoted()&&spot.getVehicle()==vehicle) {  
	                    	
	                    	
	                    	spot.release();
	                    	
	                        break;
	                    }
	                }

	                return "You can exit from parking lot";
	               
	            }
	            
	        }
	        return  "Undefined Car";
	                
	                
	      
	            
	       
	    }

	    public ArrayList<Vehicle> listParkedVehicles() {
	        return parkedVehicles;
	    }



		public ArrayList<ParkingSpot> getCarSpots() {
			return carSpots;
		}



		public void setCarSpots(ArrayList<ParkingSpot> carSpots) {
			this.carSpots = carSpots;
		}



		public ArrayList<ParkingSpot> getElectricCarSpots() {
			return electricCarSpots;
		}



		public void setElectricCarSpots(ArrayList<ParkingSpot> electricCarSpots) {
			this.electricCarSpots = electricCarSpots;
		}



		public ArrayList<ParkingSpot> getMotorcycleSpots() {
			return motorcycleSpots;
		}



		public void setMotorcycleSpots(ArrayList<ParkingSpot> motorcycleSpots) {
			this.motorcycleSpots = motorcycleSpots;
		}
		
		
		public int getElectricAvaliableStops() {
			int count = 0;
			for (ParkingSpot spot: electricCarSpots) {
				if(!spot.isSpoted()) {
					count++;
				}
				
			}
			return count;
		}
		
		public int getCarAvaliableStops() {
			int count = 0;
			for (ParkingSpot spot: carSpots) {
				if(!spot.isSpoted()) {
					count++;
				}
				
			}
			return count;
		}
			
			public int getMotorcycleAvaliableStops() {
				int count = 0;
				for (ParkingSpot spot: motorcycleSpots) {
					if(!spot.isSpoted()) {
						count++;
					}
					
				}
				return count;
			}
			
			
			
			public String PlateFinder(String plate) {
				
				String a = "This car is not here :)";
				for (ParkingSpot spotList : electricCarSpots) {
					if(spotList.isSpoted() && spotList.getVehicle() != null &&spotList.getVehicle().getLicansePlateNumber().equals(plate)) {
						
						a= spotList.getSpotNumber();
					}
				}
				for (ParkingSpot spotList : carSpots) {
					if(spotList.isSpoted() && spotList.getVehicle() != null &&spotList.getVehicle().getLicansePlateNumber().equals(plate)) {
						
						a= spotList.getSpotNumber();
					}
					
			}
				for (ParkingSpot spotList : motorcycleSpots) {
					if(spotList.isSpoted() && spotList.getVehicle() != null &&spotList.getVehicle().getLicansePlateNumber().equals(plate)) {
						
						a= spotList.getSpotNumber();
					}
				}
				return a;
			}
			
			
			
			// Vehicle Type Sort
			
			public List<Vehicle> sortByType() {
			    List<Vehicle> sortedVehicles = new ArrayList<>(parkedVehicles);
			    for (int i = 0; i < sortedVehicles.size(); i++) {
			        for (int j = 0; j < sortedVehicles.size() - i - 1; j++) {
			            String type1 = sortedVehicles.get(j).getClass().getSimpleName();
			            String type2 = sortedVehicles.get(j + 1).getClass().getSimpleName();
			            if (type1.compareTo(type2) > 0) {
			                Vehicle temp = sortedVehicles.get(j);
			                sortedVehicles.set(j, sortedVehicles.get(j + 1));
			                sortedVehicles.set(j + 1, temp);
			            }
			        }
			    }
			    return sortedVehicles;
			}
			
			
			//Plate Sort
			
			public List<Vehicle> sortByPlateNumber() {
			    List<Vehicle> sortedVehicles = new ArrayList<>(parkedVehicles);
			    for (int i = 0; i < sortedVehicles.size(); i++) {
			        for (int j = 0; j < sortedVehicles.size() - i - 1; j++) {
			            String plate1 = sortedVehicles.get(j).getLicansePlateNumber();
			            String plate2 = sortedVehicles.get(j + 1).getLicansePlateNumber();
			            if (plate1.compareTo(plate2) > 0) {
			                Vehicle temp = sortedVehicles.get(j);
			                sortedVehicles.set(j, sortedVehicles.get(j + 1));
			                sortedVehicles.set(j + 1, temp);
			            }
			        }
			    }
			    return sortedVehicles;
			}
			
			
			//Spot Number Sort
			public ParkingSpot findSpotByVehicle(Vehicle vehicle) {
				ParkingSpot a = null;
			    for (ParkingSpot spot : carSpots) {
			        if (spot.getVehicle() == vehicle) {
			            a = spot;
			        }
			    }
			    for (ParkingSpot spot : electricCarSpots) {
			        if (spot.getVehicle() == vehicle) {
			            a = spot;
			        }
			    }
			    for (ParkingSpot spot : motorcycleSpots) {
			        if (spot.getVehicle() == vehicle) {
			            a =spot;
			        }
			    }
			    return a;
			}
			
			
			public List<Vehicle> sortBySpotNumber() {
			    List<Vehicle> sortedVehicles = new ArrayList<>(parkedVehicles);
			    for (int i = 0; i < sortedVehicles.size(); i++) {
			        for (int j = 0; j < sortedVehicles.size() - i - 1; j++) {
			            ParkingSpot spot1 = findSpotByVehicle(sortedVehicles.get(j));
			            ParkingSpot spot2 = findSpotByVehicle(sortedVehicles.get(j + 1));
			            String spotNum1 = (spot1 != null) ? spot1.getSpotNumber() : "";
			            String spotNum2 = (spot2 != null) ? spot2.getSpotNumber() : "";
			            if (spotNum1.compareTo(spotNum2) > 0) {
			                Vehicle temp = sortedVehicles.get(j);
			                sortedVehicles.set(j, sortedVehicles.get(j + 1));
			                sortedVehicles.set(j + 1, temp);
			            }
			        }
			    }
			    return sortedVehicles;
			}
			
			
			
				
				
	    
	    


	
    
	

	
    
    
    	
    
    
    	
    
    
    
   
    
    
			
}


