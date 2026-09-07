package ${package}.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio Spring Data JPA. Provee operaciones CRUD sin escribir SQL.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
