package com.quantumradar.rules;

import java.util.Optional;

import com.quantumradar.model.Vehicle;
import com.quantumradar.model.Violation;

public interface Rule {

	Optional<Violation> evaluate(Vehicle vehicle);

	String getRuleName();
}