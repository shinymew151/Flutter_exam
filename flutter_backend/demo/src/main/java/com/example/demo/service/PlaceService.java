package com.example.demo.service;

import com.example.demo.entity.Place;
import com.example.demo.reposistory.PlaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceService {
    private final PlaceRepository repo;

    public PlaceService(PlaceRepository repo) {
        this.repo = repo;
    }

    public List<Place> getAllPlaces() {
        return repo.findAll();
    }
}
