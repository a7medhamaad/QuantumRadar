package com.quantumradar.model;

import java.time.LocalDate;
import java.util.Objects;

public final class Vehicle {

	private final String plateNumber;
	private final LocalDate date;
	private final VehicleType type;
	private final int speed;
	private final SeatbeltStatus seatbeltStatus;

	public Vehicle(String plateNumber, LocalDate date, VehicleType type, int speed, SeatbeltStatus seatbeltStatus) {
		this.plateNumber = Objects.requireNonNull(plateNumber, "plateNumber cannot be null");
		this.date = Objects.requireNonNull(date, "date cannot be null");
		this.type = Objects.requireNonNull(type, "type cannot be null");
		this.seatbeltStatus = Objects.requireNonNull(seatbeltStatus, "seatbeltStatus cannot be null");

		if (speed < 0) {
			throw new IllegalArgumentException("speed cannot be negative");
		}
		this.speed = speed;
	}

	public String getPlateNumber() {
		return plateNumber;
	}

	public LocalDate getDate() {
		return date;
	}

	public VehicleType getType() {
		return type;
	}

	public int getSpeed() {
		return speed;
	}

	public SeatbeltStatus getSeatbeltStatus() {
		return seatbeltStatus;
	}

	@Override
	public String toString() {
		return "Vehicle{" + "plateNumber='" + plateNumber + '\'' + ", date=" + date + ", type=" + type + ", speed="
				+ speed + ", seatbeltStatus=" + seatbeltStatus + '}';
	}
}