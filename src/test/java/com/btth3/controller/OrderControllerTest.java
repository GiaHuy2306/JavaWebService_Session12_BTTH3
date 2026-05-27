package com.btth3.controller;

import com.btth3.model.Order;
import com.btth3.service.OrderService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc; // Công cụ giả lập request HTTP

    @MockitoBean
    private OrderService orderService; // Mock tầng service

    @Autowired
    private ObjectMapper objectMapper; // Công cụ chuyển Object thành chuỗi JSON

    // 1. Test GET /api/orders -> HTTP 200 + mảng JSON
    @Test
    void getAllOrders_ShouldReturn200AndArray() throws Exception {
        Order o1 = new Order(1L, "Huy", "Chuột", 1, 500000.0);
        Mockito.when(orderService.getAllOrders()).thenReturn(Arrays.asList(o1));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk()) // Kỳ vọng HTTP 200
                .andExpect(jsonPath("$.size()").value(1)) // Kỳ vọng mảng có 1 phần tử
                .andExpect(jsonPath("$[0].customerName").value("Huy"));
    }

    // 2. Test GET /api/orders/{id} tìm thấy -> HTTP 200
    @Test
    void getOrderById_Found_ShouldReturn200() throws Exception {
        Order o1 = new Order(1L, "Huy", "Chuột", 1, 500000.0);
        Mockito.when(orderService.getOrderById(1L)).thenReturn(o1);

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.product").value("Chuột"));
    }

    // 3. Test GET /api/orders/{id} không tìm thấy -> HTTP 404
    @Test
    void getOrderById_NotFound_ShouldReturn404() throws Exception {
        Mockito.when(orderService.getOrderById(99L)).thenThrow(new RuntimeException("Not found"));

        mockMvc.perform(get("/api/orders/99"))
                .andExpect(status().isNotFound()); // Kỳ vọng HTTP 404
    }

    // 4. Test POST /api/orders -> HTTP 201 + body có ID
    @Test
    void createOrder_ShouldReturn201AndBodyWithId() throws Exception {
        Order inputOrder = new Order(null, "Quang", "Tai nghe", 1, 1200000.0);
        Order savedOrder = new Order(1L, "Quang", "Tai nghe", 1, 1200000.0);

        Mockito.when(orderService.addOrder(Mockito.any(Order.class))).thenReturn(savedOrder);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputOrder))) // Chuyển object sang JSON string
                .andExpect(status().isCreated()) // Kỳ vọng HTTP 210 Created
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("Quang"));
    }
}