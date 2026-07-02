package com.cowork.app;
import java.util.Date;
import java.util.Scanner;

import com.cowork.service.BookingService;
import com.cowork.util.SlotAlreadyBookedException;
import com.cowork.util.ValidationException;

public class CoworkMain {

    private static BookingService bookingService;

    public static void main(String[] args) throws SlotAlreadyBookedException {

        bookingService = new BookingService();
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Co-working Space Booking Console ---");

        // TEST 1: Create a new booking for a free slot
        try {

            boolean r = bookingService.createBooking(
                    "MEM1001",
                    "D-01",
                    new Date(),
                    "09:00",
                    "13:00");

            System.out.println(
                    r ? "BOOKING SUCCESS"
                      : "BOOKING FAILED");

        } catch (ValidationException e) {

            System.out.println(
                    "Validation Error: " + e.toString());

        } catch (Exception e) {

            System.out.println(
                    "System Error: " + e.getMessage());
        }

        // TEST 2: Cancel an existing booking
        try {

            boolean r = bookingService.cancelBooking(510001);

            System.out.println(
                    r ? "CANCEL SUCCESS"
                      : "CANCEL FAILED");

        } catch (ValidationException e) {

            System.out.println(
                    "Validation Error: " + e.toString());

        } catch (Exception e) {

            System.out.println(
                    "System Error: " + e.getMessage());
        }

        // TEST 3: Generate a usage bill for a member
        try {

            // Example period: from 1st to 31st of current month
            Date from = new Date();
            Date to = new Date();

            boolean r = bookingService.generateUsageBill(
                    "MEM1002",
                    from,
                    to);

            System.out.println(
                    r ? "BILL GENERATED"
                      : "BILL GENERATION FAILED");

        } catch (ValidationException e) {

            System.out.println(
                    "Validation Error: " + e.toString());

        } catch (Exception e) {

            System.out.println(
                    "System Error: " + e.getMessage());
        }

        sc.close();
    }
}