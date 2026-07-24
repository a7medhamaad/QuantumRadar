package com.quantumradar.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import com.quantumradar.util.AmountFormatter;

public final class Fine {

	private final Vehicle vehicle;
	private final List<Violation> violations;

	public Fine(Vehicle vehicle, List<Violation> violations) {
		this.vehicle = Objects.requireNonNull(vehicle, "vehicle cannot be null");
		this.violations = Collections.unmodifiableList(Objects.requireNonNull(violations, "violations cannot be null"));
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public List<Violation> getViolations() {
		return violations;
	}

	public double getTotalAmount() {
		return violations.stream().mapToDouble(Violation::getFineAmount).sum();
	}

	public void print() {
		System.out.println("Traffic fine for car " + vehicle.getPlateNumber());
		System.out.println("Total amount: " + AmountFormatter.format(getTotalAmount()) + " EGP");
		System.out.println("Violations:");
		for (Violation violation : violations) {
			System.out.println(violation);
		}
		System.out.println();
	}

}