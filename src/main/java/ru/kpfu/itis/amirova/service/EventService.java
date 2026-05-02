package ru.kpfu.itis.amirova.service;

import ru.kpfu.itis.amirova.entity.Event;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface EventService {
    List<Event> findAll();
    Optional<Event> findById(Long id);
    Event create(String title, String description, OffsetDateTime startTime,
                 OffsetDateTime endTime, String address, Integer maxParticipants);
    Optional<Event> update(Long id, String title, String description,
                           OffsetDateTime startTime, OffsetDateTime endTime,
                           String address, Integer maxParticipants);
    boolean delete(Long id);
}