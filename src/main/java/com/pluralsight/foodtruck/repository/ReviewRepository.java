package com.pluralsight.foodtruck.repository;

import com.pluralsight.foodtruck.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    // Finder methods
    List<Review> findByTruckId(int truckId);
}
