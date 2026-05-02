package ru.kpfu.itis.amirova.controller;

import ru.kpfu.itis.amirova.api.generated.api.EventApi;
import ru.kpfu.itis.amirova.api.generated.dto.Event;
import ru.kpfu.itis.amirova.api.generated.dto.CreateEventRequest;
import ru.kpfu.itis.amirova.api.generated.dto.UpdateEventRequest;
import ru.kpfu.itis.amirova.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class EventController implements EventApi {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @Override
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> events = eventService.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(events);
    }

    @Override
    public ResponseEntity<Event> getEventById(Long id) {
        return eventService.findById(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Event> createEvent(CreateEventRequest request) {
        ru.kpfu.itis.amirova.entity.Event created = eventService.create(
                request.getTitle(),
                request.getDescription(),
                request.getStartTime(),
                request.getEndTime(),
                request.getAddress(),
                request.getMaxParticipants()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(created));
    }

    @Override
    public ResponseEntity<Event> updateEvent(Long id, UpdateEventRequest request) {
        return eventService.update(
                        id,
                        request.getTitle(),
                        request.getDescription(),
                        request.getStartTime(),
                        request.getEndTime(),
                        request.getAddress(),
                        request.getMaxParticipants())
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Void> deleteEvent(Long id) {
        return eventService.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private Event toDto(ru.kpfu.itis.amirova.entity.Event entity) {
        return new Event()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .address(entity.getAddress())
                .maxParticipants(entity.getMaxParticipants());
    }
}