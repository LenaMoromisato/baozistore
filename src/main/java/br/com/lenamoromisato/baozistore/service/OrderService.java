package br.com.lenamoromisato.baozistore.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.lenamoromisato.baozistore.dto.CreateOrderDto;
import br.com.lenamoromisato.baozistore.model.Customer;
import br.com.lenamoromisato.baozistore.model.Order;
import br.com.lenamoromisato.baozistore.model.Product;
import br.com.lenamoromisato.baozistore.repository.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, CustomerService customerService,
            ProductService productService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.productService = productService;
    }

    public Order create(CreateOrderDto createOrderDto) {
        Customer customer = customerService.findById(createOrderDto.getCustomerId());
        Product product = productService.findById(createOrderDto.getProductId());

        Order order = new Order(customer, product, createOrderDto.getQuantity());
        return orderRepository.save(order);
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    public Order update(Long id, CreateOrderDto createOrderDto) {
        if (!orderRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado");
        }

        Order order = findById(id);
        order.setQuantity(createOrderDto.getQuantity());
        return orderRepository.save(order);
    }

    public void delete(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado");
        }

        Order order = findById(id);
        orderRepository.delete(order);
    }
}
