package org.example.customerservice.service;

import org.example.customerservice.dto.CustomerRequestDTO;
import org.example.customerservice.dto.CustomerResponseDTO;
import org.example.customerservice.dto.LoginRequestDTO;

public interface CustomerService {
    CustomerResponseDTO register(CustomerRequestDTO requestDTO);
    CustomerResponseDTO getById(Long id);
    CustomerResponseDTO login(LoginRequestDTO loginRequestDTO);
}