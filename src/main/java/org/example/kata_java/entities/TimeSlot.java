package org.example.kata_java.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter @Getter @NoArgsConstructor @AllArgsConstructor
public class TimeSlot {
	@Id @GeneratedValue
	private Long id;
	@Enumerated(EnumType.STRING)
	private DeliveryMethod deliveryMethod;
	private LocalDate date;
	private Boolean reserved;
	
}
