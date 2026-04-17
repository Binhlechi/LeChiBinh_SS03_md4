package org.example.orderservice.service;

import org.example.orderservice.dto.OrderRequestDTO;
import org.example.orderservice.dto.OrderResponseDTO;

public interface OrderService {
    OrderResponseDTO create(OrderRequestDTO requestDTO);
    OrderResponseDTO getById(Long id);
}