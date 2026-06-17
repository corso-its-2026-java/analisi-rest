package com.its.analisirest.service;

import com.its.analisirest.dto.LibroDto;

import java.util.List;

public interface AnalisiService {
    List<LibroDto> recuperaProdottiDalPrimoServizio(Long id);

    String salvaModificaNelPrimoServizio(LibroDto libroDto);
}
