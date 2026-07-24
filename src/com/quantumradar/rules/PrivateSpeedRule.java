package com.quantumradar.rules;

import java.util.Optional;

import com.quantumradar.model.Vehicle;
import com.quantumradar.model.VehicleType;
import com.quantumradar.model.Violation;

public class PrivateSpeedRule implements Rule {

	private static final int MAX_SPEED = 80;
	private static final double FINE_AMOUNT = 300.0;

	@Override
	public Optional<Violation> evaluate(Vehicle vehicle) {
		if (vehicle.getType() == VehicleType.PRIVATE && vehicle.getSpeed() > MAX_SPEED) {
			String description = "Speed of " + vehicle.getSpeed() + " exceeded max allowed " + MAX_SPEED;
			return Optional.of(new Violation(description, FINE_AMOUNT));
		}
		return Optional.empty();
	}

	@Override
	public String getRuleName() {
		return "Private Speed Rule";
	}
}