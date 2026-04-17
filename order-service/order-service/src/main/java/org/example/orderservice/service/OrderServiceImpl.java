package org.example.orderservice.service;

import org.example.orderservice.dto.OrderRequestDTO;
import org.example.orderservice.dto.OrderResponseDTO;
import org.example.orderservice.entity.Order;
import org.example.orderservice.exception.BadRequestException;
import org.example.orderservice.exception.DatabaseOperationException;
import org.example.orderservice.exception.ResourceNotFoundException;
import org.example.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderResponseDTO create(OrderRequestDTO requestDTO) {
        if (requestDTO.getQuantity() == null || requestDTO.getQuantity() <= 0) {
            throw new BadRequestException("quantity must be greater than 0");
        }

        // Giả lập giá lấy từ Product Service (ví dụ cố định 100)
        BigDecimal fakeProductPrice = BigDecimal.valueOf(100);
        BigDecimal totalAmount = fakeProductPrice.multiply(BigDecimal.valueOf(requestDTO.getQuantity()));

        Order order = new Order();
        order.setCustomerId(requestDTO.getCustomerId());
        order.setProductId(requestDTO.getProductId());
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);

        try {
            Order saved = orderRepository.save(order);
            return toResponse(saved, requestDTO.getQuantity());
        } catch (Exception e) {
            throw new DatabaseOperationException("failed to save order into database");
        }
    }

    @Override
    public OrderResponseDTO getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("order id " + id + " not found"));

        // quantity không lưu trong entity theo đề, tạm trả 0
        return toResponse(order, 0);
    }

    private OrderResponseDTO toResponse(Order order, Integer quantity) {
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerId(),
                order.getProductId(),
                quantity,
                order.getOrderDate(),
                order.getTotalAmount()
        );
    }
}