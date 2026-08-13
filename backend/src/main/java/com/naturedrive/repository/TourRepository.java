package com.naturedrive.repository;

import com.naturedrive.model.Tour;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// This is the part that feels like "magic" in Spring Boot.
// You write an EMPTY interface, extend JpaRepository<Tour, Long>
// (Tour = the entity type, Long = the type of its @Id field)
// and Spring auto-generates the implementation at runtime, giving you:
//   save(), findAll(), findById(), deleteById(), etc. for free.
public interface TourRepository extends JpaRepository<Tour, Long> {

    // Spring parses this method NAME and builds the SQL query for you.
    // "findByCategory" -> SELECT * FROM tour WHERE category = ?
    List<Tour> findByCategory(String category);
}
