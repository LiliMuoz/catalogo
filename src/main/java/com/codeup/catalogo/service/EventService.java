package com.codeup.catalogo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.codeup.catalogo.dto.EventDTO;
import com.codeup.catalogo.repository.EventRepository;
import com.codeup.catalogo.repository.VenueRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    public EventService(EventRepository eventRepository, VenueRepository venueRepository) {
        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
    }

    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll();
    }

    public EventDTO getEvent(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Evento no encontrado con id " + id
                ));
    }

    public EventDTO createEvent(EventDTO request) {
        validateName(request.getName());
        validateVenueId(request.getVenueId());
        request.setId(null);
        return eventRepository.save(request);
    }

    public EventDTO updateEvent(Long id, EventDTO request) {
        if (!eventRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Evento no encontrado con id " + id
            );
        }
        validateName(request.getName());
        validateVenueId(request.getVenueId());
        request.setId(id);
        return eventRepository.save(request);
    }

    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Evento no encontrado con id " + id
            );
        }
        eventRepository.deleteById(id);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre del evento es obligatorio."
            );
        }
    }

    private void validateVenueId(Long venueId) {
        if (venueId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El identificador del venue es obligatorio."
            );
        }
        if (!venueRepository.existsById(venueId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El venue con id " + venueId + " no existe."
            );
        }
    }
}

