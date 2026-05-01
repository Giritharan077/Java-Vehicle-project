package com.backend;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DbCode extends DbConnect{
	public int insert(Vehicle vehicle) {
		int count=0;
		try {
			String query="insert into vehicle(vehicleid,brand,model,year,price) values(?,?,?,?,?)";
			PreparedStatement pst=super.con.prepareStatement(query);
			pst.setInt(1,vehicle.getVehicleid());
			pst.setString(2,vehicle.getBrand());
			pst.setString(3,vehicle.getModel());
			pst.setInt(4,vehicle.getYear());
			pst.setDouble(5,vehicle.getPrice());
			count=pst.executeUpdate();
		}
		catch(SQLException e) {
			System.out.println("Insert Error : "+e);
		}
		return count;
	}
	public int update(Vehicle vehicle) {
		int count=0;
		try {
			String query="update vehicle set price=? where vehicleid=?";
			PreparedStatement pst=super.con.prepareStatement(query);
			pst.setDouble(1,vehicle.getPrice());
			pst.setInt(2,vehicle.getVehicleid());
			count=pst.executeUpdate();
		}
		catch(SQLException e) {
			System.out.println("Update Error : "+e);
		}
		return count;
	}
	public int delete(int vehicleid) {
		int count=0;
		try {
			String query="delete from vehicle where vehicleid=?";
			PreparedStatement pst=super.con.prepareStatement(query);
			pst.setInt(1,vehicleid);
			count=pst.executeUpdate();
		}
		catch(SQLException e) {
			System.out.println("Insert Error : "+e);
		}
		return count;
	}
	public boolean isVehicleRented(int vehicleid) {
	    try {
	        String sql = "SELECT COUNT(*) FROM rental WHERE vehicleid=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, vehicleid);
	        ResultSet rs = ps.executeQuery();
	        rs.next();
	        return rs.getInt(1) > 0;
	    } catch (Exception e) {
	        System.out.println("Check Rent Error: " + e);
	    }
	    return false;
	}

	public ArrayList<Vehicle> selectall(){
		ArrayList<Vehicle> vehicles=new ArrayList<Vehicle>();
		try {
			String query="Select * from vehicle";
			PreparedStatement pst=super.con.prepareStatement(query);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				int vid=rs.getInt("Vehicleid");
				String br=rs.getString("brand");
				String mod=rs.getString("model");
				int yea=rs.getInt("year");
				double pri=rs.getDouble("price");
				Vehicle vehicle=new Vehicle(vid,br,mod,yea,pri);
				vehicles.add(vehicle);
			}
		}
		catch(SQLException e) {
			System.out.println("Select Error : "+e);
		}
		return vehicles;
	}
	public Vehicle selectbyvid(int vehicleid) {
		Vehicle vehicle=null;
		try {
			String query="select * from vehicle where vehicleid=?";
			PreparedStatement pst=super.con.prepareStatement(query);
			pst.setInt(1,vehicleid);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
			String br=rs.getString("brand");
			String mod=rs.getString("model");
			int yea=rs.getInt("year");
			double pri=rs.getDouble("price");
			vehicle=new Vehicle(vehicleid,br,mod,yea,pri);
			}
			else {
				System.out.println("No vehicle found for id: "+vehicleid);
			}
		}
		catch(SQLException e) {
			System.out.println("Select Error : "+e);
		}
		return vehicle;
	}
	
}
