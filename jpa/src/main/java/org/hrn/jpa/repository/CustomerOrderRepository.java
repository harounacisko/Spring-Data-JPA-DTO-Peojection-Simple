package org.hrn.jpa.repository;

import org.hrn.jpa.dto.Invoice;
import org.hrn.jpa.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    @Query(value = "SELECT new org.hrn.jpa.dto.Invoice(c.id AS id, c.name, ROUND(SUM(co.price),2) AS amount)  FROM CustomerOrder AS co INNER JOIN Customer AS c ON c.id=co.customer.id GROUP BY co.customer,c.name ORDER BY SUM(co.price) DESC LIMIT 10")
    List<Invoice> getTopTen();

    @Query(value = "SELECT new org.hrn.jpa.dto.Invoice(c.id AS id, c.name, ROUND(SUM(co.price),2) AS amount)  FROM CustomerOrder AS co INNER JOIN Customer AS c ON c.id=co.customer.id WHERE co.customer.id= ?1 GROUP BY co.customer,c.name ")
    Invoice getInvoiceByCustomerId(Long id);
}
