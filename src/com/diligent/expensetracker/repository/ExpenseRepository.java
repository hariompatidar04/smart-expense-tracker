package com.diligent.expensetracker.repository;

import com.diligent.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ExpenseRepository {

    private final Map<String, Expense> expenses = new ConcurrentHashMap<>();

    public Expense save(Expense expense) {
        expenses.put(expense.getId(), expense);
        return expense;
    }

    public List<Expense> findAll() {
        return new ArrayList<>(expenses.values());
    }

    public Optional<Expense> findById(String id) {
        return Optional.ofNullable(expenses.get(id));
    }

    public boolean deleteById(String id) {
        return expenses.remove(id) != null;
    }

    public void deleteAll() {
        expenses.clear();
    }
}
