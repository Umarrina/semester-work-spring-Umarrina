package ru.kpfu.itis.amirova.service.impl;

import ru.kpfu.itis.amirova.entity.Event;
import ru.kpfu.itis.amirova.repository.EventRepository;
import ru.kpfu.itis.amirova.service.EventService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    @Override
    @Transactional
    public Event create(String title, String description, OffsetDateTime startTime,
                        OffsetDateTime endTime, String address, Integer maxParticipants) {
        Event event = new Event(title, description, startTime, endTime, address, maxParticipants);
        return eventRepository.save(event);
    }

    @Override
    @Transactional
    public Optional<Event> update(Long id, String title, String description,
                                  OffsetDateTime startTime, OffsetDateTime endTime,
                                  String address, Integer maxParticipants) {
        return eventRepository.findById(id).map(event -> {
            event.setTitle(title);
            event.setDescription(description);
            event.setStartTime(startTime);
            event.setEndTime(endTime);
            event.setAddress(address);
            event.setMaxParticipants(maxParticipants);
            return event;
        });
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        if (!eventRepository.existsById(id)) return false;
        eventRepository.deleteById(id);
        return true;
    }
}