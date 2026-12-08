package sn.unchk.Demo.Reository;

import sn.unchk.Demo.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

