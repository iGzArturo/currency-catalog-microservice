package com.scotiabank.consul.model.entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.index.Indexed;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "currencies")
public class Currency {
    @Id
    private String id;
    @Field("currency_code")
    @Indexed
    private String currencyCode;
    @Field("country_code")
    @Indexed
    private String countryCode;
    @Field("country_name")
    private String countryName;
    @Field("currency_name")
    private String currencyName;
}