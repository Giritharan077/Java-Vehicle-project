package com.backend;

public class Vehicle {
	public Vehicle(int vehicleid, String brand, String model, int year, double price) {
		super();
		this.vehicleid = vehicleid;
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.price = price;
	}
	private int vehicleid;
	private String brand;
	private String model;
	private int year;
	private double price;
	public int getVehicleid() {
		return vehicleid;
	}
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public int getYear() {
		return year;
	}
	public double getPrice() {
		return price;
	}
	public void setVehicleid(int vehicleid) {
		this.vehicleid = vehicleid;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public void setPrice(double price) {
		this.price = price;
	}
}