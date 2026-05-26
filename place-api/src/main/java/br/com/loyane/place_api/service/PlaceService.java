package br.com.loyane.place_api.service;

import br.com.loyane.place_api.dto.PlaceRequestDTO;
import br.com.loyane.place_api.dto.PlaceResponseDTO;
import br.com.loyane.place_api.model.Place;
import br.com.loyane.place_api.repository.PlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlaceService {

    private final PlaceRepository repository;

    public PlaceResponseDTO create(PlaceRequestDTO dto) {

        Place place = Place.builder()
                .name(dto.getName())
                .slug(generateSlug(dto.getName()))
                .city(dto.getCity())
                .state(dto.getState())
                .build();

        return toDTO(repository.save(place));
    }

    public List<PlaceResponseDTO> findAll(String name) {

        List<Place> places = (name != null && !name.isBlank())
                ? repository.findByNameContainingIgnoreCase(name)
                : repository.findAll();

        return places.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PlaceResponseDTO findById(Long id) {

        Place place = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Place não encontrado com id: " + id)
                );

        return toDTO(place);
    }

    public PlaceResponseDTO update(Long id, PlaceRequestDTO dto) {
        Place place = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Place não encontrado com id: " + id));

        place.setName(dto.getName());
        place.setSlug(generateSlug(dto.getName()));
        place.setCity(dto.getCity());
        place.setState(dto.getState());

        return toDTO(repository.save(place));
    }

    public void delete(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Place não encontrado com id: " + id);
        }

        repository.deleteById(id);
    }

    private String generateSlug(String name) {

        return Normalizer.normalize(name, Normalizer.Form.NFD)
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("\\s+", "-");
    }

    private PlaceResponseDTO toDTO(Place place) {

        return PlaceResponseDTO.builder()
                .id(place.getId())
                .name(place.getName())
                .slug(place.getSlug())
                .city(place.getCity())
                .state(place.getState())
                .createdAt(place.getCreatedAt())
                .updateAt(place.getUpdateAt())
                .build();
    }
}