package org.hrn.jpa.repository;

import org.hrn.jpa.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Customer,Long> {
}
