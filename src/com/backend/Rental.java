package com.backend;

import java.sql.Date;

public class Rental {
	public Rental(int vehicleid, String customerName, Date rentDate, Date returnDate, double rentPrice) {
		this.vehicleid = vehicleid;
		this.customerName = customerName;
		this.rentDate = rentDate;
		this.returnDate = returnDate;
		this.rentPrice = rentPrice;
	}
	private int rentalid;
    private int vehicleid;
    private String customerName;
    private Date rentDate;
    private Date returnDate;
    private double rentPrice;
    public int getRentalid() {
        return rentalid;
    }
	public int getVehicleid() {
		return vehicleid;
	}
	public String getCustomerName() {
		return customerName;
	}
	public Date getRentDate() {
		return rentDate;
	}
	public Date getReturnDate() {
		return returnDate;
	}
	public double getRentPrice() {
		return rentPrice;
	}

}
