package com.codeup.catalogo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.codeup.catalogo.dto.VenueDTO;
import com.codeup.catalogo.repository.VenueRepository;

@Service
public class VenueService {

    private final VenueRepository venueRepository;

    public VenueService(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    public List<VenueDTO> getAllVenues() {
        return venueRepository.findAll();
    }

    public VenueDTO getVenue(Long id) {
        return venueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Venue no encontrado con id " + id
                ));
    }

    public VenueDTO createVenue(VenueDTO request) {
        validateVenueData(request);
        request.setId(null);
        return venueRepository.save(request);
    }

    public VenueDTO updateVenue(Long id, VenueDTO request) {
        if (!venueRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Venue no encontrado con id " + id
            );
        }
        validateVenueData(request);
        request.setId(id);
        return venueRepository.save(request);
    }

    public void deleteVenue(Long id) {
        if (!venueRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Venue no encontrado con id " + id
            );
        }
        venueRepository.deleteById(id);
    }

    private void validateVenueData(VenueDTO request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre del venue es obligatorio."
            );
        }
        if (request.getCapacity() == null || request.getCapacity() < 1) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La capacidad debe ser un número positivo."
            );
        }
    }
}

