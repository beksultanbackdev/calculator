package com.example.calculator.service;

import com.example.calculator.entity.Calculation;
import com.example.calculator.repository.CalculationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class CalculationService {

    @Autowired
    private CalculationRepository calculationRepository;

    private static final Pattern VALID_EXPRESSION = Pattern.compile("^[0-9+\\-*/().\\s]+$");

    public Calculation calculateAndSave(String expression) {
        double result = evaluateExpression(expression);
        Calculation calculation = new Calculation(expression.trim(), result);
        return calculationRepository.save(calculation);
    }

    public double evaluateExpression(String expression) {
        if (!isValidExpression(expression)) {
            throw new IllegalArgumentException("Invalid expression: " + expression);
        }

        try {
            expression = expression.replaceAll("\\s+", "");
            return evaluate(expression);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error evaluating expression: " + expression, e);
        }
    }

    private double evaluate(String expression) {
        if (expression.isEmpty()) {
            return 0;
        }

        if (expression.startsWith("(") && expression.endsWith(")")) {
            return evaluate(expression.substring(1, expression.length() - 1));
        }

        int plusIndex = findLastOperator(expression, '+');
        if (plusIndex != -1) {
            return evaluate(expression.substring(0, plusIndex)) + evaluate(expression.substring(plusIndex + 1));
        }

        int minusIndex = findLastOperator(expression, '-');
        if (minusIndex != -1) {
            return evaluate(expression.substring(0, minusIndex)) - evaluate(expression.substring(minusIndex + 1));
        }

        int multiplyIndex = findLastOperator(expression, '*');
        if (multiplyIndex != -1) {
            return evaluate(expression.substring(0, multiplyIndex)) * evaluate(expression.substring(multiplyIndex + 1));
        }

        int divideIndex = findLastOperator(expression, '/');
        if (divideIndex != -1) {
            double denominator = evaluate(expression.substring(divideIndex + 1));
            if (denominator == 0) {
                throw new ArithmeticException("Division by zero");
            }
            return evaluate(expression.substring(0, divideIndex)) / denominator;
        }

        return Double.parseDouble(expression);
    }

    private int findLastOperator(String expression, char operator) {
        int parenthesesLevel = 0;
        for (int i = expression.length() - 1; i >= 0; i--) {
            char c = expression.charAt(i);
            if (c == ')') {
                parenthesesLevel++;
            } else if (c == '(') {
                parenthesesLevel--;
            } else if (c == operator && parenthesesLevel == 0) {
                return i;
            }
        }
        return -1;
    }

    private boolean isValidExpression(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return false;
        }
        return VALID_EXPRESSION.matcher(expression).matches();
    }

    public List<Calculation> getAllCalculations() {
        return calculationRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<Calculation> getCalculationById(Long id) {
        return calculationRepository.findById(id);
    }

    public Calculation updateCalculation(Long id, String newExpression) {
        Optional<Calculation> existingCalculation = calculationRepository.findById(id);
        if (existingCalculation.isPresent()) {
            Calculation calculation = existingCalculation.get();
            double newResult = evaluateExpression(newExpression);
            calculation.setExpression(newExpression.trim());
            calculation.setResult(newResult);
            return calculationRepository.save(calculation);
        }
        throw new IllegalArgumentException("Calculation not found with id: " + id);
    }

    public void deleteCalculation(Long id) {
        if (!calculationRepository.existsById(id)) {
            throw new IllegalArgumentException("Calculation not found with id: " + id);
        }
        calculationRepository.deleteById(id);
    }

    public List<Calculation> searchCalculations(String keyword) {
        return calculationRepository.findByExpressionContaining(keyword);
    }

    public long getTotalCalculationsCount() {
        return calculationRepository.countTotalCalculations();
    }
}
