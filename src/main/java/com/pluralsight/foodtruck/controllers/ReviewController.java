package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.models.User;
import com.pluralsight.foodtruck.service.ReviewService;
import com.pluralsight.foodtruck.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin
public class ReviewController {
    private final ReviewService reviewService;
    private final UserService userService;

    public ReviewController(ReviewService reviewService, UserService userService) {
        this.reviewService = reviewService;
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("permitAll()")
    public List<Review> getAll(@RequestParam(required = false) Integer truckId) {

        if (truckId != null) {
            return reviewService.getByTruckId(truckId);
        }

        return reviewService.getAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    public Review getById(@PathVariable int id) {

        if (id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The id must be 1 or more, not " + id);
        }

        Review review = reviewService.getById(id);
        if (review == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        return review;
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Review> create(@RequestBody Review review, Principal principal) {

        /*if (review.getTruckId() <= 0 || review.getUserId() <= 0 || review.getRating() < 1 || review.getRating() > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid review data");
        }*/

        int userId = userService.getIdByUsername(principal.getName());

        if (userId == -1) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User doesn't exist");
        }

        review.setUserId(userId);

        if (review.getTruckId() <= 0 || review.getRating() < 1 || review.getRating() > 5) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid review data");
            }

        Review saved = reviewService.create(review);

        if (saved == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "this review already exists");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public Review update(@PathVariable int id, @RequestBody Review review) {

        Review saved = reviewService.update(id, review);
        if (saved == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        return saved;
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable int id) {

        boolean deleted = reviewService.delete(id);
        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        return ResponseEntity.noContent().build();
    }
}
