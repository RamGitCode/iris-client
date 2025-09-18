package com.example.irisclient.controller;

import com.example.irisclient.dto.AssetResponse;
import com.example.irisclient.service.IrisApiService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assets")
public class AssetController {

    private final IrisApiService irisApiService;

    public AssetController(IrisApiService irisApiService) {
        this.irisApiService = irisApiService;
    }

    @Operation(summary = "Fetch assets from IRIS API",
            description = "Provide either x-api-key header or Authorization: Bearer <token> (or both).")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public AssetResponse getAssets(
            @RequestHeader(value = "x-api-key", required = false)
            @Parameter(in = ParameterIn.HEADER, description = "API Key", schema = @Schema(type = "string"))
                    String apiKey,

            @RequestHeader(value = "Authorization", required = false)
            @Parameter(in = ParameterIn.HEADER, description = "Authorization: Bearer <token>", schema = @Schema(type = "string"))
                    String authorization
    ) {
        String bearer = null;
        if (authorization != null && authorization.startsWith("Bearer ")) {
            bearer = authorization.substring(7);
        }
        return irisApiService.fetchAssets(apiKey, bearer);
    }
}
