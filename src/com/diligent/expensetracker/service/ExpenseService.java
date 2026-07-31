package com.diligent.expensetracker.service;

import com.diligent.expensetracker.exception.ExpenseNotFoundException;
import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public Expense addExpense(Expense expense) {
        expense.setId(UUID.randomUUID().toString());
        return repository.save(expense);
    }

    public List<Expense> getExpenses(String category) {
        List<Expense> all = repository.findAll();
        if (category == null || category.isBlank()) {
            return all;
        }
        return all.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    /**
     * @param category if non-null, total is scoped to that category (case-insensitive);
     *                 if null, total is across all expenses
     */
    public BigDecimal getTotal(String category) {
        return getExpenses(category).stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void deleteExpense(String id) {
        boolean removed = repository.deleteById(id);
        if (!removed) {
            throw new ExpenseNotFoundException(id);
        }
    }
}
