package com.stampvendor.customer.service;

import com.stampvendor.customer.dto.CustomerRequestDTO;
import com.stampvendor.customer.entity.Customer;
import com.stampvendor.customer.repo.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CustomerService {

    private CustomerRepository customerRepository;




}
