package com.example.OOps_Concepts_project;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OOpsConceptsProjectApplication {

	public static void main(String[] args) {
		
		
		Vehicle[] vehicle = {
				new Car("23 BH 0232 K", "Hyndai i20", 1000, true),
				new ElectricScooter("MH 27 AY 5456", "TVS Scooty pep+", 1500, 80)
		};
		
		int rentalDays = 3;
		
		for(Vehicle v : vehicle)
		{
			v.displayInfo(true);
			System.out.println("Rental days : " + rentalDays + " days - Rs.- " + v.calculateRentalCost(rentalDays));
			System.out.println("Insurance cost : Rs.- " + v.calculateInsurance());
			
			System.out.println("---------------------------------------------------");
			
		}
	}
}
