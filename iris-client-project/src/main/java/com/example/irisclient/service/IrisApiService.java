package com.example.irisclient.service;

import com.example.irisclient.dto.AssetResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IrisApiService {

    private final RestTemplate restTemplate;

    @Value("${iris.url}")
    private String irisUrl;

    @Value("${iris.api-key}")
    private String configuredApiKey;

    @Value("${iris.bearer-token}")
    private String configuredBearer;

    public IrisApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Call IRIS API. If apiKeyHeader is non-null it will be used for x-api-key header.
     * If bearerHeader is non-null it will be used for Authorization Bearer header.
     * If both null, the configured values from application.yml are used.
     */
    public AssetResponse fetchAssets(String apiKeyHeader, String bearerHeader) {
        String url = irisUrl;

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

        String apiKey = apiKeyHeader != null ? apiKeyHeader : configuredApiKey;
        String bearer = bearerHeader != null ? bearerHeader : configuredBearer;

        if (apiKey != null && !apiKey.isEmpty()) {
            headers.set("x-api-key", apiKey);
        }
        if (bearer != null && !bearer.isEmpty()) {
            headers.setBearerAuth(bearer);
        }

        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<AssetResponse> resp = restTemplate.exchange(url, HttpMethod.GET, entity, AssetResponse.class);
        return resp.getBody();
    }
}
