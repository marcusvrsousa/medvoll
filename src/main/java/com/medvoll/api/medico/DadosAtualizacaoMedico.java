package com.medvoll.api.medico;

import com.medvoll.api.endereco.DadosEndereco;
import jakarta.validation.constraints.NotNull;

/**
 * DadosAtualizacaoMedico
 */
public record DadosAtualizacaoMedico(
    @NotNull 
    Long id,
    String nome,
    String telefone, 
    DadosEndereco endereco
) {}
