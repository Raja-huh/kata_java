package org.example.kata_java.repository;

import org.example.kata_java.entities.DeliveryMethod;
import org.example.kata_java.entities.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.time.LocalDate;
import java.util.List;

@RepositoryRestResource
public interface TimeSlotRepository extends JpaRepository<TimeSlot, String> {
	List<TimeSlot> findByDeliveryMethodAndDate(DeliveryMethod deliveryMethod,LocalDate date);
}
