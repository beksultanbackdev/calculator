package com.example.calculator.controller;

import com.example.calculator.entity.Calculation;
import com.example.calculator.service.CalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class WebController {

    @Autowired
    private CalculationService calculationService;

    @GetMapping("/")
    public String index(Model model) {
        List<Calculation> calculations = calculationService.getAllCalculations();
        model.addAttribute("calculations", calculations);
        model.addAttribute("totalCalculations", calculationService.getTotalCalculationsCount());
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam String expression, RedirectAttributes redirectAttributes) {
        try {
            if (expression == null || expression.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Expression cannot be empty");
                return "redirect:/";
            }

            Calculation result = calculationService.calculateAndSave(expression);
            redirectAttributes.addFlashAttribute("success", "Calculation successful!");
            redirectAttributes.addFlashAttribute("lastCalculation", result);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid expression: " + e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred: " + e.getMessage());
        }

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteCalculation(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            calculationService.deleteCalculation(id);
            redirectAttributes.addFlashAttribute("success", "Calculation deleted successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    @GetMapping("/clear")
    public String clearAll(RedirectAttributes redirectAttributes) {
        try {
            List<Calculation> allCalculations = calculationService.getAllCalculations();
            for (Calculation calc : allCalculations) {
                calculationService.deleteCalculation(calc.getId());
            }
            redirectAttributes.addFlashAttribute("success", "All calculations cleared!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error clearing calculations: " + e.getMessage());
        }
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Calculation calculation = calculationService.getCalculationById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Calculation not found"));
            model.addAttribute("calculation", calculation);
            model.addAttribute("editMode", true);
            return "edit";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/";
        }
    }

    @PostMapping("/edit/{id}")
    public String updateCalculation(@PathVariable Long id, 
                                   @RequestParam String expression, 
                                   RedirectAttributes redirectAttributes) {
        try {
            if (expression == null || expression.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Expression cannot be empty");
                return "redirect:/edit/" + id;
            }

            Calculation updatedCalculation = calculationService.updateCalculation(id, expression);
            redirectAttributes.addFlashAttribute("success", "Calculation updated successfully!");
            redirectAttributes.addFlashAttribute("lastCalculation", updatedCalculation);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid expression: " + e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred: " + e.getMessage());
        }

        return "redirect:/";
    }
}
