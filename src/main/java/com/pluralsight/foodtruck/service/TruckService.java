package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.models.Truck;
import com.pluralsight.foodtruck.repository.MenuItemRepository;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import com.pluralsight.foodtruck.repository.TruckRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

// The work on trucks: reading and saving. The controller only handles requests.
@Service
public class TruckService {
    private final TruckRepository truckRepository;
    private final MenuItemRepository menuItemRepository;
    private final ReviewRepository reviewRepository;

    // Spring hands over both repositories when it creates the service
    public TruckService(TruckRepository truckRepository, MenuItemRepository menuItemRepository, ReviewRepository reviewRepository) {
        this.truckRepository = truckRepository;
        this.menuItemRepository = menuItemRepository;
        this.reviewRepository = reviewRepository;
    }

    public List<Truck> getAll() {
        return truckRepository.findAll();
    }

    public Truck getById(int id) {
        return truckRepository.findById(id).orElse(null);
    }

    public List<MenuItem> getMenu(int truckId, BigDecimal maxPrice) {
        List<MenuItem> items = menuItemRepository.findByTruckId(truckId);

        return items.stream()
                .filter(item -> maxPrice == null || item.getPrice().compareTo(maxPrice) >= 0).toList();
    }

    public List<Truck> search(String name, String city,String foodType,String description) {
        List<Truck> trucks = truckRepository.findAll();
        return trucks.stream()
                .filter(truck -> name == null || truck.getName().equalsIgnoreCase(name))
                .filter(truck -> city == null || truck.getCity().equalsIgnoreCase(city))
                .filter(truck -> foodType == null || truck.getFoodType().equalsIgnoreCase(foodType))
                .filter(truck -> description == null || truck.getDescription().equalsIgnoreCase(description))
                .collect(Collectors.toList());
    }

    public List<Review> getReview(int truckId) {
        List<Review> reviews = reviewRepository.findByTruckId(truckId);

        return reviews;
    }

    public Truck create(Truck truck) {
        // id 0 means "new": save inserts a row and MySQL gives the id
        truck.setTruckId(0);
        return truckRepository.save(truck);
    }

    // Returns null when there is no truck with this id
    public Truck update(int id, Truck truck) {
        Truck existing = truckRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        // PUT replaces the truck: copy every field from the request
        existing.setName(truck.getName());
        existing.setCity(truck.getCity());
        existing.setFoodType(truck.getFoodType());
        existing.setDescription(truck.getDescription());
        return truckRepository.save(existing);
    }

    public void delete(int id) {
        truckRepository.deleteById(id);
    }
}
