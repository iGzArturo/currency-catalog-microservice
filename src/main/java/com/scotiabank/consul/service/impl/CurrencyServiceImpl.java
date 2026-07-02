package com.scotiabank.consul.service.impl;
import com.scotiabank.consul.model.dto.CurrencyCollectionResponse;
import com.scotiabank.consul.model.dto.CurrencyDTO;
import com.scotiabank.consul.model.dto.Pagination;
import com.scotiabank.consul.model.entity.Currency;
import com.scotiabank.consul.repository.CurrencyRepository;
import com.scotiabank.consul.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyServiceImpl implements CurrencyService {
    private final CurrencyRepository currencyRepository;
    @Override
    public CurrencyCollectionResponse getCurrencies(String countryCode, Pageable pageable) {
        log.debug("Getting currencies with countryCode: {} and pageable: {}", countryCode, pageable);
        Page<Currency> currencyPage;
        if (countryCode != null && !countryCode.isEmpty()) {
            currencyPage = currencyRepository.findByCountryCode(countryCode, pageable);
        } else {
            currencyPage = currencyRepository.findAll(pageable);
        }
        List<CurrencyDTO> currencyDTOs = currencyPage.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        Pagination pagination = Pagination.builder()
                .page(currencyPage.getNumber())
                .pageSize(currencyPage.getSize())
                .totalRecords((int) currencyPage.getTotalElements())
                .build();
        return CurrencyCollectionResponse.builder()
                .data(currencyDTOs)
                .pagination(pagination)
                .build();
    }
    private CurrencyDTO convertToDTO(Currency currency) {
        return CurrencyDTO.builder()
                .currencyCode(currency.getCurrencyCode())
                .countryCode(currency.getCountryCode())
                .countryName(currency.getCountryName())
                .currencyName(currency.getCurrencyName())
                .build();
    }
}