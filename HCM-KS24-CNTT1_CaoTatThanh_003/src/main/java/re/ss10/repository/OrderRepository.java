package re.ss10.repository;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Repository;
import re.ss10.model.Order;

import java.util.ArrayList;
import java.util.List;

@Repository
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderRepository {
    List<Order> orders = new ArrayList<>();
    Long currentId = 1L;

    public List<Order> findAll() {
        return orders;
    }

    public void save(Order order) {
        order.setId(currentId++);
        orders.add(order);
    }

    public void update(Order order) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(order.getId())) {
                orders.set(i, order);
                return;
            }
        }
    }

    public void delete(Long id) {
        orders.removeIf(o -> o.getId().equals(id));
    }

    public Order findById(Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean existsByOrderCode(String code) {
        return orders.stream()
                .anyMatch(o -> o.getOrderCode().equalsIgnoreCase(code));
    }

    public List<Order> search(String keyword) {
        return orders.stream()
                .filter(o ->
                        o.getOrderCode().toLowerCase().contains(keyword.toLowerCase()) ||
                                o.getCustomerName().toLowerCase().contains(keyword.toLowerCase())
                )
                .toList();
    }
}
