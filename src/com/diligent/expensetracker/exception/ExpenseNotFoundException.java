package com.diligent.expensetracker.exception;

public class ExpenseNotFoundException extends RuntimeException {

    public ExpenseNotFoundException(String id) {
        super("No expense found with id: " + id);
    }
}
