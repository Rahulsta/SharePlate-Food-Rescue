package com.shareplate.backend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<FoodListing, Long> {
    // Basic database operations (Save, Find All, Find By Id) auto-handled by Spring!
}