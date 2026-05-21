package flipkartlocal.faijane_kart.Repository;

import flipkartlocal.faijane_kart.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderRepository extends JpaRepository<Order, Integer> {
}
