package com.naturedrive.controller;

import com.naturedrive.model.Tour;
import com.naturedrive.repository.TourRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// @RestController = @Controller + @ResponseBody
// Means: every method's return value is converted straight to JSON and sent in the HTTP response.
@RestController
@RequestMapping("/api/tours")   // every endpoint here starts with /api/tours
@CrossOrigin(origins = "http://localhost:3000") // allows our React app (different port) to call this API
public class TourController {

    private final TourRepository tourRepository;

    // Constructor injection - Spring sees the constructor needs a TourRepository,
    // and automatically hands it one (Dependency Injection). You never call "new TourRepository()".
    @Autowired
    public TourController(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    // GET http://localhost:8080/api/tours  -> list all tours
    @GetMapping
    public List<Tour> getAllTours() {
        return tourRepository.findAll();
    }

    // GET http://localhost:8080/api/tours/1  -> one tour by id
    // {id} in the path becomes the method parameter via @PathVariable
    @GetMapping("/{id}")
    public Tour getTourById(@PathVariable Long id) {
        Optional<Tour> tour = tourRepository.findById(id);
        return tour.orElse(null);
    }

    // GET http://localhost:8080/api/tours/category/Mountain
    @GetMapping("/category/{category}")
    public List<Tour> getToursByCategory(@PathVariable String category) {
        return tourRepository.findByCategory(category);
    }

    // POST http://localhost:8080/api/tours  (Admin adds a new tour - matches your diagram)
    // @RequestBody: Spring reads the JSON sent by the client and converts it into a Tour object
    @PostMapping
    public Tour createTour(@RequestBody Tour tour) {
        return tourRepository.save(tour);
    }

    // PUT http://localhost:8080/api/tours/1  (Admin edits a tour)
    @PutMapping("/{id}")
    public Tour updateTour(@PathVariable Long id, @RequestBody Tour updatedTour) {
        return tourRepository.findById(id).map(tour -> {
            tour.setName(updatedTour.getName());
            tour.setLocation(updatedTour.getLocation());
            tour.setCategory(updatedTour.getCategory());
            tour.setPrice(updatedTour.getPrice());
            tour.setImageUrl(updatedTour.getImageUrl());
            tour.setDescription(updatedTour.getDescription());
            return tourRepository.save(tour);
        }).orElse(null);
    }

    // DELETE http://localhost:8080/api/tours/1
    @DeleteMapping("/{id}")
    public void deleteTour(@PathVariable Long id) {
        tourRepository.deleteById(id);
    }
}
