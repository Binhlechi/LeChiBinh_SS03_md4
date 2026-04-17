package org.example.customerservice.controller;

import org.example.customerservice.dto.CustomerRequestDTO;
import org.example.customerservice.dto.CustomerResponseDTO;
import org.example.customerservice.dto.LoginRequestDTO;
import org.example.customerservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    public CustomerResponseDTO register(@RequestBody CustomerRequestDTO requestDTO) {
        return customerService.register(requestDTO);
    }

    @GetMapping("/{id}")
    public CustomerResponseDTO getById(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @PutMapping("/login")
    public CustomerResponseDTO login(@RequestBody LoginRequestDTO loginRequestDTO) {
        return customerService.login(loginRequestDTO);
    }
}