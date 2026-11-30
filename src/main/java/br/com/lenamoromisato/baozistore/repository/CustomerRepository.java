package br.com.lenamoromisato.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.lenamoromisato.baozistore.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
