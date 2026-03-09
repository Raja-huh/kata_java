package org.example.kata_java.service;

import org.example.kata_java.entities.DeliveryMethod;
import org.example.kata_java.entities.Reservation;
import org.example.kata_java.entities.TimeSlot;
import org.example.kata_java.repository.ReservationRepository;
import org.example.kata_java.repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DeliveryService {
	
	@Autowired
	private TimeSlotRepository timeSlotRepository;
	@Autowired
	private ReservationRepository reservationRepository;
	 
	 public List<TimeSlot> getAvailableTimeSlotForDeliveryMethod(DeliveryMethod deliveryMethod){
		 List<TimeSlot> availableSlots= timeSlotRepository.findAll()
				 .stream()
				 .filter(slot -> slot.getDeliveryMethod().equals(deliveryMethod))
				 .filter(slot -> slot.getReserved() != true)
				 .toList();
		return availableSlots;
	 }
	
	public List<TimeSlot> getAvailableTimeSlotForDeliveryMethodAndDate(DeliveryMethod deliveryMethod, LocalDate date){

		List<TimeSlot> availableSlots= timeSlotRepository.findByDeliveryMethodAndDate(deliveryMethod, date)
				.stream()
				.filter(slot -> slot.getReserved() != true)
				.toList();
		return availableSlots;
	}
	 
	 public void reserveSlot(String slotId) throws Exception {
		 Optional<TimeSlot> slotOptional = timeSlotRepository.findById(slotId);
		 if(slotOptional.isPresent()){
			 if(!slotOptional.get().getReserved()){
				 slotOptional.get().setReserved(true);
				 
				 Reservation reservation = new Reservation();
				 reservation.setSelectTimeSlot(slotOptional.get());
				 reservationRepository.save(reservation);
					
			 }else{
				 throw new Exception("This slot is already booked");
			 }
			
		 }else{
			 throw new Exception("This slot is not exist");
		 }
		 
	 }
	 
}
