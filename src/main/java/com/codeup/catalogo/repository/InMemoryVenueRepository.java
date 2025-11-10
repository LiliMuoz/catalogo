package com.codeup.catalogo.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.codeup.catalogo.dto.VenueDTO;

@Repository
@Profile({"dev", "test"})
public class InMemoryVenueRepository implements VenueRepository {

    private final List<VenueDTO> venues = new ArrayList<>();
    private long nextId = 1L;

    @Override
    public List<VenueDTO> findAll() {
        return new ArrayList<>(venues);
    }

    @Override
    public Optional<VenueDTO> findById(Long id) {
        if (id == null) return Optional.empty();
        return venues.stream()
                .filter(venue -> id.equals(venue.getId()))
                .findFirst();
    }

    @Override
    public VenueDTO save(VenueDTO venue) {
        if (venue.getId() == null) {
            venue.setId(nextId++);
            venues.add(venue);
            return venue;
        }
        venues.removeIf(existing -> venue.getId().equals(existing.getId()));
        venues.add(venue);
        return venue;
    }

    @Override
    public void deleteById(Long id) {
        venues.removeIf(venue -> id.equals(venue.getId()));
    }

    @Override
    public boolean existsById(Long id) {
        return venues.stream().anyMatch(venue -> id.equals(venue.getId()));
    }
}

