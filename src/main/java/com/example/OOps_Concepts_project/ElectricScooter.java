package com.example.OOps_Concepts_project;

public class ElectricScooter extends Vehicle {

	private int batteryRangeKm;

	public ElectricScooter(String vehicleRegistartionNo, String brand, int baseRentalRate, int batteryRangeKm) {
		super(vehicleRegistartionNo, brand, baseRentalRate);
		this.batteryRangeKm = batteryRangeKm;
	}

	@Override
	public double calculateRentalCost(int days) {
		double total = getBaseRenatalRate() * days;
		return (days > 3) ? total * 0.90 : total;
	}

	@Override
	public double calculateInsurance() {
		return 5.0;
	}
}
