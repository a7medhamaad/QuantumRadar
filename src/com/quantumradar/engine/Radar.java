package com.quantumradar.engine;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import com.quantumradar.model.Fine;
import com.quantumradar.model.Vehicle;
import com.quantumradar.model.Violation;
import com.quantumradar.rules.Rule;
import com.quantumradar.util.AmountFormatter;

public class Radar {

	private final List<Rule> rules;
	private final List<Fine> fines = new ArrayList<>();
	private final Map<String, Integer> violationStatistics = new LinkedHashMap<>();

	public Radar(List<Rule> rules) {
		this.rules = new ArrayList<>(Objects.requireNonNull(rules, "rules cannot be null"));
	}

	public Optional<Fine> inspect(Vehicle vehicle) {
		Objects.requireNonNull(vehicle, "vehicle cannot be null");
		List<Violation> violations = new ArrayList<>();

		for (Rule rule : rules) {
			Optional<Violation> result = rule.evaluate(vehicle);
			result.ifPresent(violation -> {
				violations.add(violation);
				recordStatistic(rule.getRuleName());
			});
		}

		if (violations.isEmpty()) {
			return Optional.empty();
		}

		Fine fine = new Fine(vehicle, violations);
		fines.add(fine);
		return Optional.of(fine);
	}

	public void inspectAll(List<Vehicle> vehicles) {
		Objects.requireNonNull(vehicles, "vehicles cannot be null");
		for (Vehicle vehicle : vehicles) {
			inspect(vehicle);
		}
	}

	private void recordStatistic(String ruleName) {
		violationStatistics.merge(ruleName, 1, Integer::sum);
	}

	public List<Fine> getFines() {
		return List.copyOf(fines);
	}

	public Map<String, Integer> getViolationStatistics() {
		return Map.copyOf(violationStatistics);
	}

	public void printAllFines() {
		for (Fine fine : fines) {
			fine.print();
		}
	}

	public void printFinedVehiclesSummary() {
		System.out.println("===== Fined Vehicles Summary =====");
		if (fines.isEmpty()) {
			System.out.println("No fined vehicles.");
		} else {
			for (Fine fine : fines) {
				System.out.println(fine.getVehicle().getPlateNumber() + " -> "
						+ AmountFormatter.format(fine.getTotalAmount()) + " EGP");
			}
		}
		System.out.println();
	}

	public void printViolationStatistics() {
		System.out.println("===== Violation Statistics =====");
		if (violationStatistics.isEmpty()) {
			System.out.println("No violations recorded.");
		} else {
			for (Map.Entry<String, Integer> entry : violationStatistics.entrySet()) {
				System.out.println(entry.getKey() + " -> " + entry.getValue() + " time(s)");
			}
		}
		System.out.println();
	}

}