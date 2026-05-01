package com.backend;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Date;

public class RentalDbcode extends DbConnect {
	public int rentVehicle(Rental rental) {
        int count = 0;
        try {
            String query = "INSERT INTO rental(vehicleid, customer_name, rent_date, return_date, rent_price) VALUES (?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, rental.getVehicleid());
            pst.setString(2, rental.getCustomerName());
            pst.setDate(3, rental.getRentDate());
            pst.setDate(4, rental.getReturnDate());
            pst.setDouble(5, rental.getRentPrice());
            count = pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Rental Insert Error: " + e);
        }
        return count;
}

    public ArrayList<String> viewAllRentals() {
        ArrayList<String> list = new ArrayList<>();
        try {
            String query =
                "SELECT r.rentalid, v.brand, v.model, r.customer_name, r.rent_date, r.return_date, r.rent_price " +
                "FROM rental r JOIN vehicle v ON r.vehicleid = v.vehicleid";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String data =
                    rs.getInt("rentalid") + "\t" +
                    rs.getString("brand") + "\t" +
                    rs.getString("model") + "\t" +
                    rs.getString("customer_name") + "\t" +
                    rs.getDate("rent_date") + "\t" +
                    rs.getDate("return_date") + "\t" +
                    rs.getDouble("rent_price");

                list.add(data);
            }
        } catch (SQLException e) {
            System.out.println("Rental Select Error: " + e);
        }
        return list;
    }
    public String getCurrentlyRentedInfo(int vehicleid) {
        try {
            String sql =
                "SELECT customer_name, rent_date, return_date " +
                "FROM rental " +
                "WHERE vehicleid = ? " +
                "AND CURDATE() BETWEEN rent_date AND return_date";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, vehicleid);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return "RENTED by " + rs.getString("customer_name") +
                       " from " + rs.getDate("rent_date") +
                       " to " + rs.getDate("return_date");
            }
        } catch (Exception e) {
            System.out.println("Rental Info Error: " + e);
        }
        return null;
    }

    public boolean isVehicleAvailable(int vehicleid, Date rentDate, Date returnDate) {
        try {
            String sql = "SELECT COUNT(*) FROM rental " +
                         "WHERE vehicleid = ? " +
                         "AND NOT ( ? > return_date OR ? < rent_date )";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, vehicleid);
            ps.setDate(2, rentDate);
            ps.setDate(3, returnDate);

            ResultSet rs = ps.executeQuery();
            rs.next();

            return rs.getInt(1) == 0;
        } catch (Exception e) {
            System.out.println("Availability Check Error: " + e);
        }
        return false;
    }


}
	
