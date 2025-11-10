package com.codeup.catalogo.repository;

import java.util.List;
import java.util.Optional;

import com.codeup.catalogo.dto.VenueDTO;

public interface VenueRepository {

    List<VenueDTO> findAll();

    Optional<VenueDTO> findById(Long id);

    VenueDTO save(VenueDTO venue);

    void deleteById(Long id);

    boolean existsById(Long id);
}

