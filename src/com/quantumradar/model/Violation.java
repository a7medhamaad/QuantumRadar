package com.quantumradar.model;

import java.util.Objects;

import com.quantumradar.util.AmountFormatter;

public final class Violation {

	private final String description;
	private final double fineAmount;

	public Violation(String description, double fineAmount) {
		this.description = Objects.requireNonNull(description, "description cannot be null");
		if (fineAmount < 0) {
			throw new IllegalArgumentException("fineAmount cannot be negative");
		}
		this.fineAmount = fineAmount;
	}

	public String getDescription() {
		return description;
	}

	public double getFineAmount() {
		return fineAmount;
	}

	@Override
	public String toString() {
		return "- " + description + " : " + AmountFormatter.format(fineAmount) + " EGP";
	}

}