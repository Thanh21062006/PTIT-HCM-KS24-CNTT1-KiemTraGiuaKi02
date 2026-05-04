package re.ss10.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import re.ss10.model.Order;
import re.ss10.repository.OrderRepository;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class OrderService {
    OrderRepository orderRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public void save(Order order) {
        orderRepository.save(order);
    }

    public void update(Order order) {
        orderRepository.update(order);
    }

    public void delete(Long id) {
        orderRepository.delete(id);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id);
    }

    public boolean existsByOrderCode(String code) {
        return orderRepository.existsByOrderCode(code);
    }

    public List<Order> search(String keyword) {
        return orderRepository.search(keyword);
    }
}
