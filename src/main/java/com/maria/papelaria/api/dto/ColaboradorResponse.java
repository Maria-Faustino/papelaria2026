package com.maria.papelaria.api.dto;

import com.maria.papelaria.domain.FuncaoColaborador;
import com.maria.papelaria.domain.Status;

import java.time.LocalDate;

public record ColaboradorResponse(Long id, Long pessoaId, String nome, String email,
                                  String cpf, Status status, String matricula,
                                  FuncaoColaborador funcao, LocalDate dataAdmissao) { }
