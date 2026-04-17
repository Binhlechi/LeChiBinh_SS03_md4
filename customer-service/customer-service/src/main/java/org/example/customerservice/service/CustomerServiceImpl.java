package org.example.customerservice.service;

import org.example.customerservice.dto.CustomerRequestDTO;
import org.example.customerservice.dto.CustomerResponseDTO;
import org.example.customerservice.dto.LoginRequestDTO;
import org.example.customerservice.entity.Customer;
import org.example.customerservice.exception.BadRequestException;
import org.example.customerservice.exception.ResourceNotFoundException;
import org.example.customerservice.repository.CustomerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponseDTO register(CustomerRequestDTO requestDTO) {
        if (customerRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new BadRequestException("email already exists");
        }

        Customer customer = new Customer();
        customer.setFullName(requestDTO.getFullName());
        customer.setEmail(requestDTO.getEmail());
        customer.setPassword(passwordEncoder.encode(requestDTO.getPassword()));

        Customer saved = customerRepository.save(customer);
        return toResponseDTO(saved);
    }

    @Override
    public CustomerResponseDTO getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("customer id " + id + " not found"));
        return toResponseDTO(customer);
    }

    @Override
    public CustomerResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Customer customer = customerRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new BadRequestException("email or password incorrect"));

        boolean matched = passwordEncoder.matches(loginRequestDTO.getPassword(), customer.getPassword());
        if (!matched) {
            throw new BadRequestException("email or password incorrect");
        }

        return toResponseDTO(customer);
    }

    private CustomerResponseDTO toResponseDTO(Customer c) {
        return new CustomerResponseDTO(c.getId(), c.getFullName(), c.getEmail());
    }
}