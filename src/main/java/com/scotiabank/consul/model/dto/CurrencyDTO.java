package com.scotiabank.consul.model.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyDTO {
    @JsonProperty("currency_code")
    @NotNull
    @Size(max = 3)
    private String currencyCode;
    @JsonProperty("country_code")
    @NotNull
    @Size(max = 2)
    private String countryCode;
    @JsonProperty("country_name")
    @Size(max = 100)
    private String countryName;
    @JsonProperty("currency_name")
    @Size(max = 50)
    private String currencyName;
}