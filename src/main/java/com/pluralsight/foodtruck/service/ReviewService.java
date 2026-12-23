package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }
    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    public List<Review> getByTruckId(int truckId) {
        return reviewRepository.findByTruckId(truckId);
    }

    public Review getById(int id) {
        return reviewRepository.findById(id).orElse(null);
    }

    public Review create(Review review) {
        return reviewRepository.save(review);
    }

    public Review update(int id, Review review) {
        Review existing = reviewRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setTruckId(review.getTruckId());
        existing.setUserId(review.getUserId());
        existing.setRating(review.getRating());
        existing.setComment(review.getComment());

        return reviewRepository.save(existing);
    }

    public boolean delete(int id) {
        if (!reviewRepository.existsById(id)) {
            return false;
        }

        reviewRepository.deleteById(id);
        return true;
    }
}
