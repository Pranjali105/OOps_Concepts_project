package com.example.OOps_Concepts_project;

public abstract class Vehicle implements Insuarble {

	private String vehicleRegistrationNo;
	private String brand;
	private int baseRenatlRate;

	public Vehicle(String vehicleRegistrationNo, String brand, int baseRenatalRate) {
		this.vehicleRegistrationNo = vehicleRegistrationNo;
		this.brand = brand;
		this.baseRenatlRate = baseRenatalRate;
	}

	public String getVehicleRegistrationNo() {
		return vehicleRegistrationNo;
	}

	public void setVehicleRegistrationNo(String vehicleRegistrationNo) {
		this.vehicleRegistrationNo = vehicleRegistrationNo;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getBaseRenatalRate() {
		return baseRenatlRate;
	}

	public void setBaseRenatalRate(int baseRenatlRate) {
		if (baseRenatlRate > 0) {
			this.baseRenatlRate = baseRenatlRate;
		} else {
			throw new IllegalArgumentException("Base rental rate must be greater than 0");
		}
	}

	public void displayInfo() {
		System.out.println("Vehicle : " + brand + " [" + vehicleRegistrationNo + "]");
	}

	public void displayInfo(boolean includeRate) {
		displayInfo();
		System.out.println("Base Rental Rate : " + baseRenatlRate + " per day");
	}
	
	public abstract double calculateRentalCost(int days);
}
