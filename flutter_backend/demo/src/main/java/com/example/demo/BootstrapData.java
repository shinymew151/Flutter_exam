package com.example.demo;

import com.example.demo.entity.Place;
import com.example.demo.reposistory.PlaceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {
    private final PlaceRepository repo;

    public BootstrapData(PlaceRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new Place("Ha Long Bay", "UNESCO site with limestone karsts.", "https://images.unsplash.com/photo-1508261301723-5f23c8e30b1c?q=80&w=1000&auto=format&fit=crop", "Quang Ninh, Vietnam"));
            repo.save(new Place("Hoi An", "Charming ancient town with lanterns.", "https://images.unsplash.com/photo-1549887534-4d85b2f8e3f9?q=80&w=1000&auto=format&fit=crop", "Quang Nam, Vietnam"));
            repo.save(new Place("Sa Pa", "Rice terraces and hill tribes.", "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?q=80&w=1000&auto=format&fit=crop", "Lao Cai, Vietnam"));
        }
    }
}
