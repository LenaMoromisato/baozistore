package br.com.lenamoromisato.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.lenamoromisato.baozistore.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
