package com.maria.papelaria.api.dto;

import com.maria.papelaria.domain.Status;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representação de um categoria")
public record CategoriaResponse(
        @Schema(description = "Identificador do grupo", example = "1")
        Long id,
        @Schema(description = "Nome do grupo", example = "Papelaria")
        String nome,
        @Schema(description = "Situação do grupo", example = "ATIVO")
        Status status) {
}
