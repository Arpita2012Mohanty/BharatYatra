package com.bharatyatra;

import com.bharatyatra.model.Attraction;
import com.bharatyatra.service.AttractionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attractions")
@CrossOrigin("*")
public class AttractionController {

    private final AttractionService service;

    public AttractionController(AttractionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Attraction> getAllAttractions() {
        return service.getAllAttractions();
    }

    @PostMapping
    public Attraction addAttraction(@RequestBody Attraction attraction) {
        return service.saveAttraction(attraction);
    }
}