package com.diligent.expensetracker.service;

import com.diligent.expensetracker.exception.ExpenseNotFoundException;
import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExpenseServiceTest {

    private ExpenseService service;

    @BeforeEach
    void setUp() {
        service = new ExpenseService(new ExpenseRepository());
    }

    private Expense expense(String title, String amount, String category, String date) {
        return new Expense(null, title, new BigDecimal(amount), category, LocalDate.parse(date));
    }

    @Test
    void addExpense_assignsServerGeneratedId() {
        Expense saved = service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));

        assertThat(saved.getId()).isNotNull().isNotBlank();
    }

    @Test
    void getExpenses_withNoFilter_returnsEverything() {
        service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));
        service.addExpense(expense("Bus ticket", "2.00", "Transport", "2026-07-02"));

        assertThat(service.getExpenses(null)).hasSize(2);
    }

    @Test
    void getExpenses_filtersByCategory_caseInsensitive() {
        service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));
        service.addExpense(expense("Bus ticket", "2.00", "Transport", "2026-07-02"));

        List<Expense> food = service.getExpenses("food"); // deliberately lowercase

        assertThat(food).hasSize(1);
        assertThat(food.get(0).getTitle()).isEqualTo("Coffee");
    }

    @Test
    void getExpenses_unknownCategory_returnsEmptyList() {
        service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));

        assertThat(service.getExpenses("Rent")).isEmpty();
    }

    @Test
    void getTotal_withNoExpenses_isZero() {
        assertThat(service.getTotal(null)).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void getTotal_sumsAllExpenses() {
        service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));
        service.addExpense(expense("Lunch", "10.25", "Food", "2026-07-02"));
        service.addExpense(expense("Bus ticket", "2.00", "Transport", "2026-07-02"));

        assertThat(service.getTotal(null)).isEqualByComparingTo(new BigDecimal("16.75"));
    }

    @Test
    void getTotal_scopedToCategory() {
        service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));
        service.addExpense(expense("Lunch", "10.25", "Food", "2026-07-02"));
        service.addExpense(expense("Bus ticket", "2.00", "Transport", "2026-07-02"));

        assertThat(service.getTotal("Food")).isEqualByComparingTo(new BigDecimal("14.75"));
    }

    @Test
    void deleteExpense_removesIt() {
        Expense saved = service.addExpense(expense("Coffee", "4.50", "Food", "2026-07-01"));

        service.deleteExpense(saved.getId());

        assertThat(service.getExpenses(null)).isEmpty();
    }

    @Test
    void deleteExpense_unknownId_throwsNotFound() {
        assertThatThrownBy(() -> service.deleteExpense("does-not-exist"))
                .isInstanceOf(ExpenseNotFoundException.class);
    }
}
