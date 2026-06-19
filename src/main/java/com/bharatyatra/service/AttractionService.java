package com.bharatyatra.service;

import com.bharatyatra.model.Attraction;
import com.bharatyatra.repository.AttractionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttractionService {

    private final AttractionRepository repository;

    public AttractionService(AttractionRepository repository) {
        this.repository = repository;
    }

    public List<Attraction> getAllAttractions() {
        return repository.findAll();
    }

    public Attraction saveAttraction(Attraction attraction) {
        return repository.save(attraction);
    }

    public void deleteAttraction(Long id) {
        repository.deleteById(id);
    }
}