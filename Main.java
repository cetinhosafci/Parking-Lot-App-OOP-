package Final;
//Mert Altıntaş Çetin Hoşafçı Kaan Bostan

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Main {
public static void main(String[] args) {
	ParkingLots parking = new ParkingLots();
	

	
		
		//Frame
		
		JFrame f = new JFrame("Parking Lot Application");
				
		//Button
		
		JButton btnPark = new JButton("Park");
		JButton btnExit = new JButton("Exit");
		JButton btnListed = new JButton("List Parked Vehicles");
		JButton btnShow = new JButton("Show Avaliable Spots");
		JButton btnFind = new JButton("Find a Vehicle's Parking Spot");
		
		
		
		//Parking Lot Application
		
		btnPark.setBounds(50,50,200,100);
		btnExit.setBounds(345,50,200,100);
		btnListed.setBounds(20,250,180,70);
		btnShow.setBounds(210,250,180,70);
		btnFind.setBounds(400,250,180,70);
		
		f.add(btnPark);
		f.add(btnExit);
		f.add(btnListed);
		f.add(btnShow);
		f.add(btnFind);
		
		
//******************************************************Park**************************************************
		
		btnPark.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				
				f.dispose();
				JFrame p = new JFrame("Parking Lot Application");
				
				
				
				JLabel vehicleType = new JLabel("Vehicle Type");

				p.add(vehicleType);
				vehicleType.setBounds(80,40,100,40);
				
				
				JLabel licensePlate = new JLabel("License Plate");
				
				p.add(licensePlate);
				licensePlate.setBounds(80,80,100,40);
				
				JLabel Number = new JLabel("Number");
		
				
				p.add(Number);
				Number.setBounds(98,92,100,40);
				
				
				//Combo BOX
				
				String arr[] = {"Electric Car","Car","Motorcycle"}; 
				JComboBox TypeCombo = new JComboBox(arr);
				TypeCombo.setBounds(200,42,150,30);
				p.add(TypeCombo);
				
				
				//Check Availability
				
				JButton checkAva = new JButton("Check Availability");
				p.add(checkAva);
				checkAva.setBounds(400,40,150,40);
				
				
				
				JLabel spotFound = new JLabel();
				p.add(spotFound);
				spotFound.setBounds(150,200,250,50);
				
				JLabel spotFoundNumber = new JLabel();
				p.add(spotFoundNumber);
				spotFoundNumber.setBounds(150,220,250,50);
				
			
				
				JLabel spotFoundNumber2 = new JLabel();
				p.add(spotFoundNumber2);
				spotFoundNumber2.setBounds(150,250,250,50);
				
				//License Text Field
				
				 JTextField enterLicense = new JTextField();
			        enterLicense.setBounds(200, 92, 150, 30);
			        p.add(enterLicense);
			        
				
				
				
				
				checkAva.addActionListener(new ActionListener(){

					@Override
					public void actionPerformed(ActionEvent e) {
						Vehicle vehicle;
						
				
						
						if(enterLicense.getText().trim().isEmpty()) {
							spotFoundNumber2.setText("Please enter the License Plate");
							spotFoundNumber.setText("");
							
							
						}
						else if(((String)TypeCombo.getSelectedItem()).equals("Car")&& parking.getCarAvaliableStops()>0 ) {
							vehicle = new Car(enterLicense.getText());
							System.out.println((parking.getCarAvaliableStops()));
							
										
						spotFoundNumber.setText("Avaliable spots found for "+TypeCombo.getSelectedItem());
						spotFoundNumber2.setText("Your Spot Number is "+parking.parkVehicle(vehicle).getSpotNumber());
						
						}
						
						// Check type to Electric vehicle and create object
						else if(((String)TypeCombo.getSelectedItem()).equals("Electric Car") &&parking.getElectricAvaliableStops()>0 ) {
							vehicle = new ElectricCar(enterLicense.getText());
							System.out.println((parking.getElectricAvaliableStops()));
							
										
							spotFoundNumber.setText("Avaliable spots found for "+TypeCombo.getSelectedItem());
							spotFoundNumber2.setText("Your Spot Number is "+parking.parkVehicle(vehicle).getSpotNumber());
						}
						// Check type to Motorcycle and create object
						else if(((String)TypeCombo.getSelectedItem()).equals("Motorcycle")&&parking.getMotorcycleAvaliableStops()>0 ) {
							vehicle = new Motorcycle(enterLicense.getText());
							System.out.println((parking.getMotorcycleAvaliableStops()));
							
										
							spotFoundNumber.setText("Avaliable spots found for "+TypeCombo.getSelectedItem());
							spotFoundNumber2.setText("Your Spot Number is "+parking.parkVehicle(vehicle).getSpotNumber());
						
						} else {
							 spotFoundNumber.setText("No available spots found for "+ TypeCombo.getSelectedItem());
							 spotFoundNumber2.setText("");
							
						}
						}
						
						
						
						

						
					
					
				});
				
				//License Text Field
				
				 
			        
				
				
				//Return Home in Park
				
				
				
				JButton btnReturn = new JButton("Return Home");
				
				
				
				btnReturn.setBounds(450,320,150,40);
				
				p.add(btnReturn);
				
				btnReturn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					p.dispose();
					
					
					f.setVisible(true);
				}
				});
				
				
				
				
				p.setSize(620,400);
				p.setLayout(null);
				p.setVisible(true);
				p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				
			}
		});
		
		
//******************************************Exit********************************
		
		btnExit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				f.dispose();
				JFrame p = new JFrame("Parking Lot Application");
				
				 JTextField license = new JTextField();
			        license.setBounds(200, 92, 150, 30);
			        p.add(license);
			        
			        
				
				
				
				//Exit Type
				JLabel exit = new JLabel("Exit");

				p.add(exit);
				exit.setBounds(280,20,100,40);
				
				//License Text
				JLabel licensePlate = new JLabel("License Plate");
				
				p.add(licensePlate);
				licensePlate.setBounds(80,80,100,40);
				
				JLabel Number = new JLabel("Number");
		
				
				p.add(Number);
				Number.setBounds(98,92,100,40);
				
				//find
				
				JButton find = new JButton("Find");
				p.add(find);
				find.setBounds(415,80,60,40);
				
				JLabel exitInfo = new JLabel();
				p.add(exitInfo);
				exitInfo.setBounds(200,200,250,50);
				
				find.addActionListener(new ActionListener(){

					@Override
					public void actionPerformed(ActionEvent e) {
						
						
						exitInfo.setText(parking.exitVehicle(license.getText()));
				
						
						
						
						
					}
					
				});
				
				//Return Home
				
				JButton btnReturn = new JButton("Return Home");
				
				
				
				btnReturn.setBounds(225,320,150,40);
				
				p.add(btnReturn);
				
				
				
				btnReturn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					p.dispose();
					
					
					f.setVisible(true);
				}
				});
				
				
				

				
				
				
				
				
				
				
				
				p.setSize(620,400);
				p.setLayout(null);
				p.setVisible(true);
				p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				
			
			
			
			};
		});
		
		//********************************************List Parked Vehicle***********************************************************************
		
		
		btnListed.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				f.dispose();
				JFrame p = new JFrame("Parking Lot Application");
				
				
				JLabel parkedVehicles = new JLabel("Parked Vehicles");

				p.add(parkedVehicles);
				parkedVehicles.setBounds(100,5,100,40);
				
				JLabel sortBy = new JLabel("Sort By;");

				p.add(sortBy);
				sortBy.setBounds(140,35,100,40);
				
				String arr[] = {"Type","Plate Number","Spot Number"}; 
				JComboBox TypeCombo = new JComboBox(arr);
				TypeCombo.setBounds(200,42,150,30);
				p.add(TypeCombo);
				
				
				
		        
		        
		        
		        //Table
		        List<Vehicle> listforshow;
		        listforshow = parking.listParkedVehicles();
		        Object[][] tableData = new Object[listforshow.size()][3];
		        for(int i =0; i<listforshow.size(); i++) {
		        	Vehicle vehicle = listforshow.get(i);
                    String spotNumber = parking.findSpotByVehicle(vehicle).getSpotNumber();
                    tableData[i][0] = vehicle.getClass().getSimpleName();
                    tableData[i][1] = vehicle.getLicansePlateNumber();
                    tableData[i][2] = spotNumber;
		        	
		        }
		        String[] columns = {"Type", "Plate Number", "Spot Number"};
		        
		        //Table
		        JTable table = new JTable(tableData, columns) {
		        	@Override
		        	// to avoid changing variables by user
		        	 public boolean isCellEditable(int row, int column) {
		                 return false;
		        	 }
		        	
		        };
		        table.setBounds(100, 80, 350, 200);
		        p.add(table);
		        
		        JScrollPane scrollPane = new JScrollPane(table);
		        scrollPane.setBounds(100, 80, 400, 200); 
		        p.add(scrollPane);
		        
		        
		        
		        
		        
		        TypeCombo.addActionListener(new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent e) {
						String selectedSort = (String) TypeCombo.getSelectedItem();
		                List<Vehicle> sortedVehicles;
		                
		                if (selectedSort.equals("Type")) {
		                    sortedVehicles = parking.sortByType();
		                } else if (selectedSort.equals("Plate Number")) {
		                    sortedVehicles = parking.sortByPlateNumber();
		                } else {
		                    sortedVehicles = parking.sortBySpotNumber();
		                }

		                // Update JTable
		                Object[][] data = new Object[sortedVehicles.size()][3];
		                for (int i = 0; i < sortedVehicles.size(); i++) {
		                    Vehicle vehicle = sortedVehicles.get(i);
		                    String spotNumber = parking.findSpotByVehicle(vehicle).getSpotNumber();
		                    data[i][0] = vehicle.getClass().getSimpleName();
		                    data[i][1] = vehicle.getLicansePlateNumber();
		                    data[i][2] = spotNumber;
		                }
		                table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
						
						
					}
		        	
		        });
				
				
				
				
				
				
				
				
				
				
				
				
				//Return Home in List
				JButton btnReturn = new JButton("Return Home");
				
				
				
				btnReturn.setBounds(450,320,150,40);
				
				p.add(btnReturn);
				
				btnReturn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					p.dispose();
					
					
					f.setVisible(true);
				}
				});
				
				
				
				
				
				
				p.setSize(620,400);
				p.setLayout(null);
				p.setVisible(true);
				p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				
			}
			
		});
		
		//************************************AVALIABLE SPOTS************************************
		
		btnShow.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				f.dispose();
				JFrame p = new JFrame("Parking Lot Application");
				JLabel CarSpot = new JLabel("Car");

				p.add(CarSpot);
				CarSpot.setBounds(80,60,100,40);
				
				JLabel MotorCycleSpot = new JLabel("Motorcycle");

				p.add(MotorCycleSpot);
				MotorCycleSpot.setBounds(80,120,100,40);
				
				JLabel ElectricCarSpot = new JLabel("Electric Car");

				p.add(ElectricCarSpot);
				ElectricCarSpot.setBounds(80,180,100,40);
				
				JLabel AvailableSpots = new JLabel("Available Spots");

				p.add(AvailableSpots);
				AvailableSpots.setBounds(250,30,100,40);
				
				
				JLabel NElectricCarSpot = new JLabel(parking.getElectricAvaliableStops() +" Spots available");

				p.add(NElectricCarSpot);
				NElectricCarSpot.setBounds(250,180,150,40);
				
				JLabel NMotorCycleSpot = new JLabel(parking.getMotorcycleAvaliableStops() +" Spots available");

				p.add(NMotorCycleSpot);
				NMotorCycleSpot.setBounds(250,120,150,40);
				
				JLabel NCarSpot = new JLabel(parking.getCarAvaliableStops()+" Spots available");

				p.add(NCarSpot);
				NCarSpot.setBounds(250,60,150,40);
				
				
				//Return Home
				
				JButton btnReturn = new JButton("Return Home");
				btnReturn.setBounds(450,320,150,40);
				
				p.add(btnReturn);
				
				btnReturn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					p.dispose();
					
					
					f.setVisible(true);
					
					
					
				}
				});
				
				
				
				
			
				p.setSize(620,400);
				p.setLayout(null);
				p.setVisible(true);
				p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			}
			
		});
		
		//**********FIND VEHICLES SPOT***********************************************
		
		btnFind.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				f.dispose();
				JFrame p = new JFrame("Parking Lot Application");
				
				JLabel AvailableSpots = new JLabel("Find a Vehicle's Spot");

				p.add(AvailableSpots);
				AvailableSpots.setBounds(220,30,150,40);
				
				JLabel licensePlate = new JLabel("License Plate");
				
				p.add(licensePlate);
				licensePlate.setBounds(80,80,100,40);
				
				JLabel Number = new JLabel("Number");
		
				
				p.add(Number);
				Number.setBounds(98,92,100,40);
				
				JLabel SpotIs = new JLabel("Parking Spot is");
		
				
				p.add(SpotIs);
				SpotIs.setBounds(80,142,100,40);
				
				
				JTextField Platefind = new JTextField();
				p.add(Platefind);
				Platefind.setBounds(180, 90, 130, 30);
				
				//Find Button
				JButton find = new JButton("Find");
				p.add(find);
				find.setBounds(315,90,120,30);
				
				JLabel plateShow = new JLabel();
				p.add(plateShow);
				
				find.addActionListener(new ActionListener(){
					

					@Override
					public void actionPerformed(ActionEvent e) {
						

						
						plateShow.setBounds(200,142,150,40);
						plateShow.setText(parking.PlateFinder(Platefind.getText().toUpperCase()));
						
						
						
						
				
						
						
						
						
					}
					
				});
				
				
				
				
				
				
				//Return Home
				
				JButton btnReturn = new JButton("Return Home");
				btnReturn.setBounds(225,320,150,40);
				
				p.add(btnReturn);
				
				btnReturn.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					p.dispose();
					
					
					f.setVisible(true);
				}
				});
				;
				p.setSize(620,400);
				p.setLayout(null);
				p.setVisible(true);
				p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				
				
				
				
			}
			
			
		});
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		f.setSize(620,400);
		f.setLayout(null);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		
		
	
	}

}
