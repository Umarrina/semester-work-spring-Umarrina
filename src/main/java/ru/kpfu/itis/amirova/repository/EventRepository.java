package ru.kpfu.itis.amirova.repository;

import ru.kpfu.itis.amirova.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}