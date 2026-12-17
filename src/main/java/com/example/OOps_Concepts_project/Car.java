package com.example.OOps_Concepts_project;

public class Car extends Vehicle{
	
	private boolean isAirConditingCar;

	public Car(String vehicleRegistartionNo, String brand, int baseRentalRate, boolean isAirConditingCar) {
		super(vehicleRegistartionNo, brand, baseRentalRate);
		this.isAirConditingCar = isAirConditingCar;
	}
	
	@Override
	public double calculateRentalCost(int days)
	{
		double acCharges = (isAirConditingCar ? 0.15 * days: 0);
		return (getBaseRenatalRate() * days) + acCharges;
		
	}

	@Override
	public double calculateInsurance() {		
		return getBaseRenatalRate() * 0.10;
	}
	
}
