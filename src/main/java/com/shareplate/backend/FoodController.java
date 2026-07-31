package com.shareplate.backend;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/food")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class FoodController {

    private final FoodRepository foodRepository;
    private final GeminiService geminiService;

    public FoodController(FoodRepository foodRepository, GeminiService geminiService) {
        this.foodRepository = foodRepository;
        this.geminiService = geminiService;
    }

    @PostMapping("/add")
    public FoodListing addFood(@RequestBody FoodListing foodListing) {
        return foodRepository.save(foodListing);
    }

    @GetMapping("/all")
    public List<FoodListing> getAllFood() {
        return foodRepository.findAll();
    }

    // New Endpoint: Test Gemini AI Analysis
    @PostMapping("/analyze")
    public Map<String, String> analyzeFood(@RequestBody Map<String, String> payload) {
        String foodTitle = payload.get("title");
        String aiResult = geminiService.analyzeFood(foodTitle);
        return Map.of("analysis", aiResult);
    }
}