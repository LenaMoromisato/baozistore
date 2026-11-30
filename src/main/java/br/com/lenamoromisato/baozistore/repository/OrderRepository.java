package br.com.lenamoromisato.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.lenamoromisato.baozistore.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
