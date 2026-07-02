package com.scotiabank.consul.service;
import com.scotiabank.consul.model.dto.CurrencyCollectionResponse;
import org.springframework.data.domain.Pageable;
public interface CurrencyService {
    CurrencyCollectionResponse getCurrencies(String countryCode, Pageable pageable);
}