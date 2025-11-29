package com.example.weather.repository;

import com.example.weather.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface LocationRepository extends JpaRepository<Location, Long> {

    // Lokalizacje według kraju (z paginacją)
    Page<Location> findByCountry(String country, Pageable pageable);

    // Znajdź jedną lokalizację po nazwie miasta
    Location findByCity(String city);
}
