package com.quantumradar.util;

public final class AmountFormatter {

	private AmountFormatter() {
	}

	public static String format(double amount) {
		if (amount == (long) amount) {
			return String.valueOf((long) amount);
		}
		return String.valueOf(amount);
	}
}