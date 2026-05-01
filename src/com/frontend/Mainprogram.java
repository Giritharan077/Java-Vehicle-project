package com.frontend;

import java.util.ArrayList;
import java.util.Scanner;

import com.backend.DbCode;
import com.backend.Rental;
import com.backend.RentalDbcode;
import com.backend.Vehicle;

public class Mainprogram {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		DbCode dbcode=new DbCode();
		try {
			System.out.println("------Vehicle Details Program-------");
			while(true) {
				System.out.println("1. Add New");
				System.out.println("2. View All");
				System.out.println("3. Update");
				System.out.println("4. Remove");
				System.out.println("5. Rent Vehicle");
				System.out.println("6. View Rentals");
				System.out.println("7. Exit");
				System.out.println("Your Choice: ");
				int choice=s.nextInt();
				s.nextLine();
				if(choice==7) {
					System.out.println("Thank You");
					break;
				}
				switch(choice) {
				case 1:
					System.out.print("VehicleId : ");
					int vid=s.nextInt();
					s.nextLine();
					System.out.print("Brand : ");
					String brand=s.nextLine();
					System.out.print("Model : ");
					String model=s.nextLine();
					System.out.print("Year : ");
					int year=s.nextInt();
					s.nextLine();
					System.out.println("Price : ");
					double price=s.nextDouble();
					s.nextLine();
					Vehicle vehicle=new Vehicle(vid,brand,model,year,price);
					int count=dbcode.insert(vehicle);
					System.out.println(count==0?"Not Saved":"Saved");
					break;
				case 2:
					ArrayList<Vehicle> vehicles=dbcode.selectall();
					for(Vehicle veh:vehicles) {
						System.out.print(veh.getVehicleid()+"\t");
						System.out.print(veh.getBrand()+"\t");
						System.out.print(veh.getModel()+"\t");
						System.out.print(veh.getYear()+"\t");
						System.out.println(veh.getPrice());
					}
					break;
				case 3:
					System.out.println("Enter vehicle id to modify: ");
					int vehid=s.nextInt();
					s.nextLine();
					Vehicle veh=dbcode.selectbyvid(vehid);
					if(veh!=null) {
						System.out.println(veh.getVehicleid()+"\t");
						System.out.println(veh.getBrand()+"\t");
						System.out.println(veh.getModel()+"\t");
						System.out.println(veh.getYear()+"\t");
						System.out.println(veh.getPrice());
						System.out.println("New Price: ");
						double pri=s.nextDouble();
						s.nextLine();
						veh.setPrice(pri);
						dbcode.update(veh);
						System.out.println("Updated");
					}
					else {
						System.out.println("Invalid Brand");
					}
					break;
				case 4:
				    System.out.println("Enter vehicle id to remove : ");
				    int veid = s.nextInt();
				    s.nextLine();

				    Vehicle rembr = dbcode.selectbyvid(veid);
				    if (rembr != null) {

				        // 🚫 CHECK BEFORE DELETE
				        if (dbcode.isVehicleRented(veid)) {
				            System.out.println("Cannot delete vehicle. It has rental history.");
				            break;
				        }

				        System.out.println(rembr.getVehicleid()+"\t");
				        System.out.println(rembr.getBrand()+"\t");
				        System.out.println(rembr.getModel()+"\t");
				        System.out.println(rembr.getYear()+"\t");
				        System.out.println(rembr.getPrice());

				        System.out.println("Are you sure to delete this?");
				        System.out.println("1. Yes");
				        System.out.println("2. No");
				        int confirm = s.nextInt();
				        s.nextLine();

				        if (confirm == 1) {
				            int del = dbcode.delete(veid);
				            System.out.println(del > 0 ? "Deleted Successfully" : "Delete Failed");
				        } else {
				            System.out.println("Not Deleted");
				        }
				    } else {
				        System.out.println("Invalid Vehicle ID");
				    }
				    break;

				case 5:
				    System.out.print("Vehicle ID: ");
				    int rvid = s.nextInt();
				    s.nextLine();

				    Vehicle v = dbcode.selectbyvid(rvid);
				    if (v == null) {
				        System.out.println("Invalid Vehicle ID");
				        break;
				    }

				    RentalDbcode rentaldb = new RentalDbcode();

				    // ✅ 1. Check if currently rented (TODAY)
				    String rentedInfo = rentaldb.getCurrentlyRentedInfo(rvid);
				    if (rentedInfo != null) {
				        System.out.println("Vehicle is already RENTED");
				        System.out.println(rentedInfo);
				        break;
				    }

				    // ✅ 2. Ask details only if not currently rented
				    System.out.print("Customer Name: ");
				    String cname = s.nextLine();

				    System.out.print("Rent Date (yyyy-mm-dd): ");
				    String rdate = s.nextLine();

				    System.out.print("Return Date (yyyy-mm-dd): ");
				    String retdate = s.nextLine();

				    java.sql.Date rentDt = java.sql.Date.valueOf(rdate);
				    java.sql.Date returnDt = java.sql.Date.valueOf(retdate);

				    if (returnDt.before(rentDt)) {
				        System.out.println("Return date must be after rent date");
				        break;
				    }

				    // ✅ 3. Check overlap with future/past rentals
				    if (!rentaldb.isVehicleAvailable(rvid, rentDt, returnDt)) {
				        System.out.println("Vehicle not available for selected dates");
				        break;
				    }

				    System.out.print("Rent Price: ");
				    double rprice = s.nextDouble();
				    s.nextLine();

				    Rental rental = new Rental(rvid, cname, rentDt, returnDt, rprice);
				    int rc = rentaldb.rentVehicle(rental);

				    System.out.println(rc > 0 ? "Vehicle Rented Successfully" : "Rental Failed");
				    break;

				case 6:
					RentalDbcode rdb1 = new RentalDbcode();
				    ArrayList<String> rentals = rdb1.viewAllRentals();
				    for (String r : rentals) {
				        System.out.println(r);
				    }
				    break;
					
				default:
					System.out.println("Invalid Choice");
					
				}
				System.out.println("----------------------------------");
				
			}
		}
		catch(Exception e) {
			System.out.println("Some error: "+e);
		}
		s.close();
	}

}
