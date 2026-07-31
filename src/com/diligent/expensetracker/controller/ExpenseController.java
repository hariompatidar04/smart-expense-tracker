package com.diligent.expensetracker.controller;

import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // POST /api/expenses
    @PostMapping
    public ResponseEntity<Expense> addExpense(@Valid @RequestBody Expense expense) {
        Expense saved = service.addExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/expenses
    // GET /api/expenses?category=Food
    @GetMapping
    public ResponseEntity<List<Expense>> getExpenses(
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(service.getExpenses(category));
    }

    // GET /api/expenses/total
    // GET /api/expenses/total?category=Food
    @GetMapping("/total")
    public ResponseEntity<Map<String, Object>> getTotal(
            @RequestParam(required = false) String category) {
        BigDecimal total = service.getTotal(category);
        Map<String, Object> body = category == null
                ? Map.of("total", total)
                : Map.of("total", total, "category", category);
        return ResponseEntity.ok(body);
    }

    // DELETE /api/expenses/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable String id) {
        service.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
