package com.its.analisirest.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibroDto {

    private Long id;

    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;
    private Integer annoPubblicazione;
    private Double prezzo;
}