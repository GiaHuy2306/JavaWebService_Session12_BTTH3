package com.btth3.service;

import com.btth3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService; // Inject trực tiếp class cần test

    @BeforeEach
    void setUp() {
        // Làm sạch và khởi tạo lại dữ liệu trước mỗi case test
        orderService = new OrderService();
        orderService.addOrder(new Order(null, "Gia Huy", "Laptop ASUS", 1, 20000000.0));
    }

    // 1. Test lấy danh sách không rỗng
    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> result = orderService.getAllOrders();
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    // 2. Test tìm thấy Order theo ID
    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);
        assertNotNull(order);
        assertEquals("Gia Huy", order.getCustomerName());
    }

    // 3. Test ném ngoại lệ khi không tìm thấy ID
    @Test
    void getOrderById_NotFound_ThrowException() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(99L);
        });
        assertTrue(exception.getMessage().contains("Không tìm thấy đơn hàng"));
    }

    // 4. Test thêm mới thành công (ID tự tăng lên 2)
    @Test
    void addOrder_Success() {
        Order newOrder = new Order(null, "Minh Quang", "Bàn phím cơ", 2, 3000000.0);
        Order saved = orderService.addOrder(newOrder);

        assertNotNull(saved.getId());
        assertEquals(2L, saved.getId());
        assertEquals(2, orderService.getAllOrders().size());
    }

    // 5. Test cập nhật thành công
    @Test
    void updateOrder_Success() {
        Order updateInfo = new Order(null, "Gia Huy Đẹp Trai", "Laptop ASUS ROG", 1, 25000000.0);
        Order updated = orderService.updateOrder(1L, updateInfo);

        assertEquals("Gia Huy Đẹp Trai", updated.getCustomerName());
        assertEquals("Laptop ASUS ROG", updated.getProduct());
    }

    // 6. Test xóa thành công, kích thước mảng giảm đi
    @Test
    void deleteOrder_RemovesElement() {
        boolean isDeleted = orderService.deleteOrder(1L);
        assertTrue(isDeleted);
        assertEquals(0, orderService.getAllOrders().size());
    }
}