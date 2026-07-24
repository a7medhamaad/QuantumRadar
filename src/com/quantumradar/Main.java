package com.quantumradar;

import java.time.LocalDate;
import java.util.List;

import com.quantumradar.engine.Radar;
import com.quantumradar.model.SeatbeltStatus;
import com.quantumradar.model.Vehicle;
import com.quantumradar.model.VehicleType;
import com.quantumradar.rules.PrivateSpeedRule;
import com.quantumradar.rules.Rule;
import com.quantumradar.rules.SeatbeltRule;
import com.quantumradar.rules.TruckSpeedRule;

public class Main {

	public static void main(String[] args) {

		List<Rule> rules = List.of(new SeatbeltRule(), new TruckSpeedRule(), new PrivateSpeedRule());

		Radar radar = new Radar(rules);

		List<Vehicle> vehicles = List.of(
				new Vehicle("ABC123", LocalDate.of(2026, 7, 1), VehicleType.PRIVATE, 95, SeatbeltStatus.NOT_FASTENED),

				new Vehicle("TRK777", LocalDate.of(2026, 7, 2), VehicleType.TRUCK, 75, SeatbeltStatus.FASTENED),

				new Vehicle("BUS111", LocalDate.of(2026, 7, 3), VehicleType.BUS, 150, SeatbeltStatus.FASTENED),

				new Vehicle("XYZ999", LocalDate.of(2026, 7, 4), VehicleType.PRIVATE, 70, SeatbeltStatus.FASTENED));

		radar.inspectAll(vehicles);

		radar.printAllFines();
		radar.printFinedVehiclesSummary();
		radar.printViolationStatistics();
	}
}