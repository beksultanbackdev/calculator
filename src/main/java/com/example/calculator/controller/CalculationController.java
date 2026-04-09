package com.example.calculator.controller;

import com.example.calculator.dto.CalculationRequest;
import com.example.calculator.entity.Calculation;
import com.example.calculator.service.CalculationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/calculations")
public class CalculationController {

    @Autowired
    private CalculationService calculationService;

    @PostMapping("/calculate")
    public ResponseEntity<Calculation> calculate(@Valid @RequestBody CalculationRequest request) {
        try {
            Calculation result = calculationService.calculateAndSave(request.getExpression());
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Calculation>> getAllCalculations() {
        List<Calculation> calculations = calculationService.getAllCalculations();
        return ResponseEntity.ok(calculations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Calculation> getCalculationById(@PathVariable Long id) {
        Optional<Calculation> calculation = calculationService.getCalculationById(id);
        return calculation.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Calculation> updateCalculation(
            @PathVariable Long id,
            @Valid @RequestBody CalculationRequest request) {
        try {
            Calculation updatedCalculation = calculationService.updateCalculation(id, request.getExpression());
            return ResponseEntity.ok(updatedCalculation);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCalculation(@PathVariable Long id) {
        try {
            calculationService.deleteCalculation(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Calculation>> searchCalculations(@RequestParam String keyword) {
        List<Calculation> calculations = calculationService.searchCalculations(keyword);
        return ResponseEntity.ok(calculations);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        long totalCalculations = calculationService.getTotalCalculationsCount();
        Map<String, Object> stats = Map.of(
            "totalCalculations", totalCalculations
        );
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/evaluate")
    public ResponseEntity<Map<String, Object>> evaluateExpression(@RequestParam String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        try {
            double result = calculationService.evaluateExpression(expression);
            Map<String, Object> response = Map.of(
                "expression", expression.trim(),
                "result", result
            );
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
