package org.example.kata_java.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Setter @Getter @AllArgsConstructor @NoArgsConstructor
public class Reservation {

	
	@Id @GeneratedValue
	private String id;
	@Enumerated(EnumType.STRING)
	private DeliveryMethod deliveryMethod;
	@ManyToOne
	@JoinColumn(name = "timeSlotId")
	private TimeSlot selectTimeSlot;
}
