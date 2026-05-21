package flipkartlocal.faijane_kart.Repository;

import flipkartlocal.faijane_kart.Entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productsRepository extends JpaRepository<Products,Integer> {
    Products findByName(String name);
}
