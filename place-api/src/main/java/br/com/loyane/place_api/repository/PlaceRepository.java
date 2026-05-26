package br.com.loyane.place_api.repository;

import br.com.loyane.place_api.model.Place;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlaceRepository extends JpaRepository<Place, Long> {

    // Busca por nome (parcial, case-insensitive)
    List<Place> findByNameContainingIgnoreCase(String name);

    Optional<Place> findBySlug(String slug);
}
