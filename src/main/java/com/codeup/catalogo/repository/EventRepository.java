package com.codeup.catalogo.repository;

import java.util.List;
import java.util.Optional;

import com.codeup.catalogo.dto.EventDTO;

public interface EventRepository {

    List<EventDTO> findAll();

    Optional<EventDTO> findById(Long id);

    EventDTO save(EventDTO event);

    void deleteById(Long id);

    boolean existsById(Long id);
}

