package com.makemytrip.makemytrip.config;

import com.makemytrip.makemytrip.models.Flight;
import com.makemytrip.makemytrip.models.Hotel;
import com.makemytrip.makemytrip.models.Users;
import com.makemytrip.makemytrip.repositories.FlightRepository;
import com.makemytrip.makemytrip.repositories.HotelRepository;
import com.makemytrip.makemytrip.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(
            FlightRepository flightRepo,
            HotelRepository hotelRepo,
            UserRepository userRepo,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            // ---------- USER ----------
            if (userRepo.count() == 0) {
                Users demoUser = new Users();
                demoUser.setFirstName("Demo");
                demoUser.setLastName("User");
                demoUser.setEmail("demo@makemytrip.com");
                demoUser.setPassword(passwordEncoder.encode("demo123"));
                demoUser.setRole("USER");
                demoUser.setPhoneNumber("9999999999");
                userRepo.save(demoUser);
            }

            // ---------- FLIGHTS ----------
            if (flightRepo.count() == 0) {
                Flight f1 = new Flight();
                f1.setFlightName("IndiGo 6E-203");
                f1.setFrom("Chennai");
                f1.setTo("Delhi");
                f1.setDepartureTime("10:00");
                f1.setArrivalTime("12:30");
                f1.setPrice(5200);
                f1.setAvailableSeats(120);

                Flight f2 = new Flight();
                f2.setFlightName("Air India AI-101");
                f2.setFrom("Bangalore");
                f2.setTo("Mumbai");
                f2.setDepartureTime("14:00");
                f2.setArrivalTime("15:45");
                f2.setPrice(4500);
                f2.setAvailableSeats(90);

                flightRepo.save(f1);
                flightRepo.save(f2);
            }

            // ---------- HOTELS ----------
            if (hotelRepo.count() == 0) {
                Hotel h1 = new Hotel();
                h1.setHotelName("Taj Residency");
                h1.setLocation("Delhi");
                h1.setPricePerNight(8000);
                h1.setAvailableRooms(20);
                h1.setAmenities("WiFi, Pool, Breakfast");

                Hotel h2 = new Hotel();
                h2.setHotelName("ITC Grand");
                h2.setLocation("Mumbai");
                h2.setPricePerNight(7000);
                h2.setAvailableRooms(15);
                h2.setAmenities("WiFi, Gym, Breakfast");

                hotelRepo.save(h1);
                hotelRepo.save(h2);
            }

            System.out.println("✅ Demo data initialized");
        };
    }
}
