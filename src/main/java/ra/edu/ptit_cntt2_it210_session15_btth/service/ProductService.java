package ra.edu.ptit_cntt2_it210_session15_btth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it210_session15_btth.model.entity.Product;
import ra.edu.ptit_cntt2_it210_session15_btth.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Page<Product> searchProducts(String name, Double min, Double max, int page) {
        int validatedPage = (page < 0) ? 0 : page;

        if (min != null && max != null && min > max) {
            Double temp = min;
            min = max;
            max = temp;
        }

        Pageable pageable = PageRequest.of(validatedPage, 10, Sort.by("price").descending());
        return productRepository.findAll(
                Specification.where(ProductSpecifications.hasName(name))
                        .and(ProductSpecifications.hasPriceBetween(min, max)),
                pageable
        );
    }
}
