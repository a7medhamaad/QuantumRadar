package com.quantumradar.rules;

import java.util.Optional;

import com.quantumradar.model.SeatbeltStatus;
import com.quantumradar.model.Vehicle;
import com.quantumradar.model.Violation;

public class SeatbeltRule implements Rule {

	private static final double FINE_AMOUNT = 100.0;

	@Override
	public Optional<Violation> evaluate(Vehicle vehicle) {
		if (vehicle.getSeatbeltStatus() == SeatbeltStatus.NOT_FASTENED) {
			return Optional.of(new Violation("Seatbelt not fastened", FINE_AMOUNT));
		}
		return Optional.empty();
	}

	@Override
	public String getRuleName() {
		return "Seatbelt Rule";
	}
}