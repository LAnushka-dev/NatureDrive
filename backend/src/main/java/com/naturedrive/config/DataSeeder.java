package com.naturedrive.config;

import com.naturedrive.model.Tour;
import com.naturedrive.repository.TourRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// @Configuration = this class defines beans (objects Spring manages) for the app
@Configuration
public class DataSeeder {

    // A CommandLineRunner bean's run() method fires ONCE, right after the app finishes starting up.
    // Useful for seeding demo data - great for your interview demo, no manual data entry needed.
    @Bean
    CommandLineRunner seedDatabase(TourRepository tourRepository) {
        return args -> {
            tourRepository.save(new Tour("Kashmir Valley Trek", "Kashmir", "Mountain", 15000.0,
                    "https://images.unsplash.com/photo-1506905925346-21bda4d32df4",
                    "A breathtaking trek through the mighty peaks of Kashmir."));

            tourRepository.save(new Tour("Goa Beach Escape", "Goa", "Beach", 8000.0,
                    "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2",
                    "Sun, sand and the tranquil embrace of Goa's hidden coves."));

            tourRepository.save(new Tour("Gir Wildlife Safari", "Gujarat", "Safari", 6000.0,
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801",
                    "Untamed wilderness calling for adventure among lions and forest trails."));

            tourRepository.save(new Tour("Himalayan Base Camp", "Himachal Pradesh", "Mountain", 22000.0,
                    "https://images.unsplash.com/photo-1519681393784-d120267933ba",
                    "Discover hidden gems and stunning landscapes near the Himalayan base camps."));
        };
    }
}
