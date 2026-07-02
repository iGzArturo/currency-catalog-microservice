package com.scotiabank.consul.repository;
import com.scotiabank.consul.model.entity.Currency;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository 
public interface CurrencyRepository extends MongoRepository<Currency, String> {
    Page<Currency> findByCountryCode(String countryCode, Pageable pageable);
}