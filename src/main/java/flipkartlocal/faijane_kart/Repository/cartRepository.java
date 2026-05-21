package flipkartlocal.faijane_kart.Repository;

import flipkartlocal.faijane_kart.Entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface cartRepository extends JpaRepository<Cart,Integer> {
    List<Cart>findByUserId(int userId);
}
