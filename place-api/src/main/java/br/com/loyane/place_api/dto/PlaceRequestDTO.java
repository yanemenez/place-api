package br.com.loyane.place_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlaceRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @NotBlank(message = "Cidade é obrigatória")
    private String city;

    @NotBlank(message = "Estado é obrigatório")
    private String state;

}
