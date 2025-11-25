package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.DnaRequest;
import org.example.dto.StatsResponse;
import org.example.service.MutantService;
import org.example.service.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
@Validated
@Tag(name = "Mutant API", description = "Endpoints for mutant detection and statistics")
public class MutantController {

    private final MutantService mutantService;
    private final StatsService statsService;

    @Operation(summary = "Check if a DNA sequence belongs to a mutant",
            responses = {
                    @ApiResponse(responseCode = "200", description = "DNA belongs to a mutant"),
                    @ApiResponse(responseCode = "403", description = "DNA belongs to a human"),
                    @ApiResponse(responseCode = "400", description = "Invalid DNA sequence")
            })
    @PostMapping("/mutant")
    public ResponseEntity<Void> isMutant(@Valid @RequestBody DnaRequest dnaRequest) {
        boolean isMutant = mutantService.isMutant(dnaRequest.getDna());
        return new ResponseEntity<>(isMutant ? HttpStatus.OK : HttpStatus.FORBIDDEN);
    }

    @Operation(summary = "Get statistics of DNA verifications",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully")
            })
    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> getStats() {
        return ResponseEntity.ok(statsService.getStats());
    }
}
