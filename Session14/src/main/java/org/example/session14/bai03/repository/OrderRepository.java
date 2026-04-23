package org.example.session14.bai03.repository;

import org.example.session14.bai03.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
