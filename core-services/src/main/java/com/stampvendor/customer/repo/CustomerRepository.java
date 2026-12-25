package com.stampvendor.customer.repo;

import com.stampvendor.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existByMobileNumber(String mobileNumber);

    boolean existByMobileNumberAndIdNot(String email, Long id);
}
