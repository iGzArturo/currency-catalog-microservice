package com.scotiabank.consul.controller;
import com.scotiabank.consul.model.dto.CurrencyCollectionResponse;
import com.scotiabank.consul.service.CurrencyService;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@RequestMapping("/currencies")
@RequiredArgsConstructor
@Validated
public class CurrencyController {
    private final CurrencyService currencyService;
    private static final int DEFAULT_PAGE = 0;
    private static final int DEFAULT_PAGE_SIZE = 20;
    private static final int MAX_PAGE_SIZE = 1000;
    /**
     * GET /currencies
     * Obtener catálogo de monedas con filtro opcional por país
     * 
     * @param countryCode Código de país ISO 3166-1 alpha-2 (opcional)
     * @param page Número de página (opcional, default: 0)
     * @param pageSize Tamaño de página (opcional, default: 20, max: 1000)
     * @return CurrencyCollectionResponse con lista de monedas y paginación
     */
    @GetMapping
    public ResponseEntity<CurrencyCollectionResponse> getCurrencies(
            @RequestParam(value = "country_code", required = false)
            @Pattern(regexp = "^[A-Z]{2}$", message = "Country code must be 2 uppercase letters")
            @Size(max = 2, message = "Country code must be exactly 2 characters")
            String countryCode,
            @RequestParam(value = "page", required = false, defaultValue = "0")
            Integer page,
            @RequestParam(value = "page_size", required = false, defaultValue = "20")
            Integer pageSize) {
        log.info("GET /currencies - countryCode: {}, page: {}, pageSize: {}", 
                countryCode, page, pageSize);
        // Validar y ajustar parámetros de paginación
        int validPage = (page != null && page >= 0) ? page : DEFAULT_PAGE;
        int validPageSize = (pageSize != null && pageSize > 0) 
                ? Math.min(pageSize, MAX_PAGE_SIZE) 
                : DEFAULT_PAGE_SIZE;
        Pageable pageable = PageRequest.of(validPage, validPageSize);
        CurrencyCollectionResponse response = currencyService.getCurrencies(countryCode, pageable);
        log.info("Successfully retrieved {} currencies", response.getData().size());
        return ResponseEntity.ok(response);
    }
}