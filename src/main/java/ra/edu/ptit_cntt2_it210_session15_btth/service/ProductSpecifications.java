package ra.edu.ptit_cntt2_it210_session15_btth.service;

import org.springframework.data.jpa.domain.Specification;
import ra.edu.ptit_cntt2_it210_session15_btth.model.entity.Product;

public class ProductSpecifications {
    public static Specification<Product> hasName(String name) {
        return (root, query, cb) -> (name == null || name.isEmpty())
                ? cb.conjunction() : cb.like(root.get("productName"), "%" + name + "%");
    }

    public static Specification<Product> hasPriceBetween(Double min, Double max) {
        return (root, query, cb) -> {
            if (min == null && max == null) return cb.conjunction();
            if (min != null && max != null) return cb.between(root.get("price"), min, max);
            if (min != null) return cb.greaterThanOrEqualTo(root.get("price"), min);
            return cb.lessThanOrEqualTo(root.get("price"), max);
        };
    }
}
