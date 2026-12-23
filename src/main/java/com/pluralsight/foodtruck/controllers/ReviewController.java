package com.pluralsight.foodtruck.controllers;
import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.models.User;
import com.pluralsight.foodtruck.service.ReviewService;
import com.pluralsight.foodtruck.service.UserService;
import jakarta.validation.Valid;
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
    public List<Review> getAll(@RequestParam(required = false) Integer truckId) {
        return reviewService.search(truckId);
    }

    @GetMapping("/{id}")
    public Review getById(@PathVariable int id) {

        Review review = reviewService.getById(id);

        if (review == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        return review;

    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Review> create(@Valid @RequestBody Review review, Principal principal) {

        User user = userService.getByUserName(principal.getName());
        review.setUserId(user.getId());

        Review saved = reviewService.create(review);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

}
