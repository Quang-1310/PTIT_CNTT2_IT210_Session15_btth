package ra.edu.ptit_cntt2_it210_session15_btth.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it210_session15_btth.model.dto.ProductMobileDTO;
import ra.edu.ptit_cntt2_it210_session15_btth.model.entity.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    List<Product> findByCategoryAndStatusTrue(String category);

    @Query("SELECT p FROM Product p WHERE p.status = true")
    Page<Product> findTopExpensiveProducts(Pageable pageable);

    List<ProductMobileDTO> findByStatusTrue();
}
