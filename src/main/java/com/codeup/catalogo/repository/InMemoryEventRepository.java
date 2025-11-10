package com.codeup.catalogo.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.codeup.catalogo.dto.EventDTO;

@Repository
@Profile({"dev", "test"})
public class InMemoryEventRepository implements EventRepository {

    private final List<EventDTO> events = new ArrayList<>();
    private long nextId = 1L;

    @Override
    public List<EventDTO> findAll() {
        return new ArrayList<>(events);
    }

    @Override
    public Optional<EventDTO> findById(Long id) {
        if (id == null) return Optional.empty();
        return events.stream()
                .filter(event -> id.equals(event.getId()))
                .findFirst();
    }

    @Override
    public EventDTO save(EventDTO event) {
        if (event.getId() == null) {
            event.setId(nextId++);
            events.add(event);
            return event;
        }
        events.removeIf(existing -> event.getId().equals(existing.getId()));
        events.add(event);
        return event;
    }

    @Override
    public void deleteById(Long id) {
        events.removeIf(event -> id.equals(event.getId()));
    }

    @Override
    public boolean existsById(Long id) {
        return events.stream().anyMatch(event -> id.equals(event.getId()));
    }
}

