package com.alura.library.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public record LibroDTOResponse(
        int count,
        List<LibroDTO> results
) {
}
