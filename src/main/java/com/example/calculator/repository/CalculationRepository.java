package com.example.calculator.repository;

import com.example.calculator.entity.Calculation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CalculationRepository extends JpaRepository<Calculation, Long> {
    
    @Query("SELECT c FROM Calculation c ORDER BY c.createdAt DESC")
    List<Calculation> findAllByOrderByCreatedAtDesc();
    
    Optional<Calculation> findByExpression(String expression);
    
    @Query("SELECT c FROM Calculation c WHERE c.expression LIKE %:keyword% ORDER BY c.createdAt DESC")
    List<Calculation> findByExpressionContaining(@Param("keyword") String keyword);
    
    @Query("SELECT COUNT(c) FROM Calculation c")
    long countTotalCalculations();
}
