package com.its.analisirest.service.serviceImpl;

import com.its.analisirest.dto.LibroDto;
import com.its.analisirest.service.AnalisiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

// ===================================================================
// SERVICE: La Logica di Comunicazione e Analisi
// ===================================================================
@Service
public class AnalisiServiceImpl implements AnalisiService {

    @Autowired
    private RestClient restClient;

    /**
     * Recupera la lista dei libri dal primo microservizio (8080) via chiamata HTTP GET.
     */
    public List<LibroDto> recuperaProdottiDalPrimoServizio(Long id) {
        try {
            return restClient.get()
                    .uri(uriBuilder -> {
                        uriBuilder.path("/api/libri");
                        // Se l'id non è null, lo aggiunge come query param (?id=...)
                        if (id != null) {
                            uriBuilder.queryParam("id", id);
                        }
                        return uriBuilder.build();
                    })
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<LibroDto>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Errore di connessione: il Servizio Libri (8080) non risponde. Dettaglio: " + e.getMessage());
        }
    }

    @Override
    public String salvaModificaNelPrimoServizio(LibroDto libroDto) {
        try {
            return restClient.post()
                    .uri("/api/libri/salva-modifica") // L'endpoint esposto dal Servizio Libri
                    .body(libroDto)                  // Passiamo il DTO nel body della POST
                    .retrieve()
                    .body(String.class);             // Ci aspettiamo una stringa come risposta
        } catch (Exception e) {
            // Intercettiamo l'errore per evitare crash se il servizio è offline
            throw new RuntimeException("Errore di connessione: impossibile salvare il libro. Il Servizio Libri (8080) non risponde. Dettaglio: " + e.getMessage());
        }
    }


}