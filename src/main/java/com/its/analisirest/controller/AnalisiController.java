package com.its.analisirest.controller;

import com.its.analisirest.dto.LibroDto;
import com.its.analisirest.service.AnalisiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ===================================================================
// CONTROLLER: Esposizione delle API di Analisi (Porta 8081)
// ===================================================================
@RestController
@RequestMapping("/api/analisi")
class AnalisiController {

    @Autowired
    private AnalisiService analisiService;

    /**
     * Endpoint per ottenere i libri.
     * URL: http://localhost:8081/api/analisi/libri
     */
    @GetMapping("/libri")
    public ResponseEntity<?> getLibri(@RequestParam(required = false) Long id) {
        try {
            List<LibroDto> libriDto = analisiService.recuperaProdottiDalPrimoServizio(id);
            return ResponseEntity.ok(libriDto);
        } catch (RuntimeException e) {
            // Se il servizio 8080 è spento, rispondiamo con un errore chiaro senza mandare in crash l'applicazione
            return ResponseEntity.status(503).body(e.getMessage());
        }
    }

    @PostMapping("/salva-modifica")
    public ResponseEntity<?> salvaModificaLibro(@RequestBody LibroDto libroDto) {
        try {
            String risposta = analisiService.salvaModificaNelPrimoServizio(libroDto);
            return ResponseEntity.ok(risposta);
        } catch (RuntimeException e) {
            // Gestione dell'errore se il servizio 8080 è offline
            return ResponseEntity.status(503).body(e.getMessage());
        }
    }

}