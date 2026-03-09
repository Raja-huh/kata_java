package org.example.kata_java.web;

import org.example.kata_java.entities.DeliveryMethod;
import org.example.kata_java.entities.TimeSlot;
import org.example.kata_java.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/delivery")
public class DeliveryMethodController {
	@Autowired
	private DeliveryService deliveryService;
	
	@GetMapping("/slots/{deliveryMethod}")
	public List<TimeSlot> getAvailableSlots(@PathVariable DeliveryMethod deliveryMethod){
		return deliveryService.getAvailableTimeSlotForDeliveryMethod(deliveryMethod);
	}
	
	@GetMapping("/slots/{deliveryMethod}/slots")
	public List<TimeSlot> getAvailableTimeSlots(@PathVariable DeliveryMethod deliveryMethod, @RequestParam LocalDate date){
		return deliveryService.getAvailableTimeSlotForDeliveryMethodAndDate(deliveryMethod, date);
	}
	
	@PostMapping("/slots/{id}/reserve")
	public void reserve(@PathVariable String id) throws Exception {
		deliveryService.reserveSlot(id);
	}
	
}
