package com.diligent.expensetracker.controller;

import com.diligent.expensetracker.repository.ExpenseRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ExpenseRepository repository;

    @BeforeEach
    void resetState() {
        repository.deleteAll();
    }

    private String addExpense(String title, String amount, String category, String date) throws Exception {
        Map<String, Object> payload = Map.of(
                "title", title, "amount", amount, "category", category, "date", date);

        String response = mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        return objectMapper.readTree(response).get("id").asText();
    }

    @Test
    void addExpense_returns201WithGeneratedId() throws Exception {
        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Coffee","amount":4.50,"category":"Food","date":"2026-07-01"}"""))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", not(emptyOrNullString())))
                .andExpect(jsonPath("$.title", is("Coffee")));
    }

    @Test
    void addExpense_blankTitle_returns400WithMessage() throws Exception {
        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"","amount":4.50,"category":"Food","date":"2026-07-01"}"""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.messages[0]", containsString("title")));
    }

    @Test
    void addExpense_negativeAmount_returns400() throws Exception {
        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Coffee","amount":-5,"category":"Food","date":"2026-07-01"}"""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.messages[0]", containsString("amount")));
    }

    @Test
    void getExpenses_filtersByCategoryQueryParam() throws Exception {
        addExpense("Coffee", "4.50", "Food", "2026-07-01");
        addExpense("Bus ticket", "2.00", "Transport", "2026-07-02");

        mockMvc.perform(get("/api/expenses").param("category", "Transport"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Bus ticket")));
    }

    @Test
    void getTotal_returnsSumAcrossAllExpenses() throws Exception {
        addExpense("Coffee", "4.50", "Food", "2026-07-01");
        addExpense("Bus ticket", "2.00", "Transport", "2026-07-02");

        mockMvc.perform(get("/api/expenses/total"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total", is(6.50)));
    }

    @Test
    void deleteExpense_unknownId_returns404() throws Exception {
        mockMvc.perform(delete("/api/expenses/does-not-exist"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error", is("Not Found")));
    }

    @Test
    void deleteExpense_existingId_returns204ThenGoneFromList() throws Exception {
        String id = addExpense("Coffee", "4.50", "Food", "2026-07-01");

        mockMvc.perform(delete("/api/expenses/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/expenses"))
                .andExpect(jsonPath("$[?(@.id == '" + id + "')]", hasSize(0)));
    }
}
