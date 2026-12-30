
package com.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.booking.entity.Booking;
import com.booking.entity.Service;
import com.booking.repository.BookingRepository;
import com.booking.repository.ServiceRepository;
import com.booking.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Booking createBooking(Booking booking) {

        // Check user
        if (!userRepository.existsById(booking.getUserId())) {
            throw new RuntimeException("User not found!");
        }

        // Check service
        Service service = serviceRepository
                .findById(booking.getServiceId())
                .orElse(null);

        if (service == null) {
            throw new RuntimeException("Service not found!");
        }
        
        if (!service.getStatus().equalsIgnoreCase("Available")) {
            throw new RuntimeException("Service is unavailable!");
        }

        // Check available slots
        if (service.getAvailableSlots() <= 0) {
            throw new RuntimeException("No slots available!");
        }

        // Reduce available slots
        service.setAvailableSlots(
                service.getAvailableSlots() - 1);

        serviceRepository.save(service);

        // Save booking
        booking.setBookingDate(java.time.LocalDateTime.now());
        booking.setStatus("Booked");

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Integer id) {
        return bookingRepository.findById(id).orElse(null);
    }

    @Transactional
    public void cancelBooking(Integer id) {

        Booking booking = getBookingById(id);

        if (booking == null) {
            throw new RuntimeException("Booking not found!");
        }

        if (booking.getStatus().equals("Cancelled")) {
            throw new RuntimeException("Booking is already cancelled!");
        }

        Service service = serviceRepository
                .findById(booking.getServiceId())
                .orElse(null);

        if (service != null) {
            service.setAvailableSlots(
                    service.getAvailableSlots() + 1);

            serviceRepository.save(service);
        }

        booking.setStatus("Cancelled");
        bookingRepository.save(booking);
    }
}
