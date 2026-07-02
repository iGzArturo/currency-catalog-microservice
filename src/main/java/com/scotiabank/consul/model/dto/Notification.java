package com.scotiabank.consul.model.dto;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Notification {
    @JsonProperty("category")
    private String category;
    @JsonProperty("code")
    private String code;
    @JsonProperty("message")
    private String message;
    @JsonProperty("description")
    private String description;
    @JsonProperty("action")
    private String action;
    @JsonProperty("metadata")
    private Map<String, Object> metadata;
    @JsonProperty("uuid")
    private UUID uuid;
    @JsonProperty("timestamp")
    private LocalDateTime timestamp;
    @JsonProperty("severity")
    private String severity;
}