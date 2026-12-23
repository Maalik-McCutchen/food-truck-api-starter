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

    public Review getById(int id) {
        return reviewRepository.findById(id).orElse(null);
    }

    public List<Review> getByTruckId(int truckId) {
        return reviewRepository.findByTruckId(truckId);
    }

    public Review create(Review review) {
        review.setReviewId(0);

        return reviewRepository.save(review);
    }

    public List<Review> search(Integer truckId) {

        if (truckId != null) {
            return getByTruckId(truckId);
        }

        return getAll();
    }
}
