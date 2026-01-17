# Parking Lot Management System

A Java-based desktop application with a Graphical User Interface (GUI) designed to manage parking operations for various vehicle types. This system automates the process of assigning spots, tracking vehicle locations, and managing exits.

## 👥 Authors
* **Mert Altıntaş**
* **Çetin Hoşafçı**
* **Kaan Bostan**

---

## 🚀 Features

* **Multi-Vehicle Support**: Handles three distinct vehicle categories: standard Cars, Electric Cars, and Motorcycles.
* **Automated Spot Allocation**: Uses a randomized selection logic to assign available spots to incoming vehicles based on their specific type.
* **Real-time Tracking**: 
    * **Find Vehicle**: Search for a vehicle's specific parking spot using its license plate number.
    * **Live Availability**: View the current number of available spots for each vehicle category at any time.
* **Data Management**:
    * **Dynamic Table**: Displays a list of all currently parked vehicles.
    * **Sorting Logic**: Capability to sort the vehicle list by **Type**, **License Plate**, or **Spot Number**.
* **Interactive GUI**: Built entirely using Java Swing, featuring intuitive buttons, text fields, and tables for ease of use.

---



## 🏗️ System Architecture

The project is built using Object-Oriented Programming (OOP) principles, including inheritance and encapsulation:

* **`Main.java`**: The entry point that manages the GUI windows and event handling.
* **`ParkingLots.java`**: The core business logic layer that handles vehicle registration, removal, and sorting.
* **`Vehicle.java`**: An abstract base class for all vehicle types.
* **`Car.java`, `ElectricCar.java`, `Motorcycle.java`**: Subclasses that define specific vehicle properties.
* **`ParkingSpot.java`**: Represents individual parking slots with status tracking.

### Parking Capacity
| Vehicle Type | Spot Prefix | Total Capacity |
| :--- | :--- | :--- |
| **Standard Car** | P | 200 Spots |
| **Electric Car** | E | 10 Spots |
| **Motorcycle** | M | 50 Spots |

---

## 🛠️ How to Run

1.  **Compile the Project**:
    Navigate to the directory containing the `Final` package and run:
    ```bash
    javac Final/*.java
    ```

2.  **Execute the Application**:
    ```bash
    java Final.Main
    ```

## 📝 Usage Guide

1.  **Parking**: Click the **Park** button, enter the license plate, and select the vehicle type to receive an assigned spot.
2.  **Finding**: Use **Find a Vehicle's Parking Spot** to enter a plate number and retrieve the location.
3.  **Exiting**: Select **Exit**, enter the license plate, and the system will release the spot for future use.
4.  **Listing**: Use **List Parked Vehicles** to see the full table and use the dropdown to sort data.
