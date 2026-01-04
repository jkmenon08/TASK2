package pl.edu.vistula.firstrestapi.product.repository;

import org.springframework.stereotype.Repository;
import pl.edu.vistula.firstrestapi.product.domain.Product;

import java.util.HashMap;
import java.util.Map;

@Repository
public class ProductRepository {

    private final Map<Long, Product> map = new HashMap<>();
    private long counter = 1;

    public Product save(Product product) {
        product.setId(counter);
        map.put(counter, product);
        counter++;
        return product;
    }

    public Product findById(Long id) {
        return map.get(id);
    }

    public Map<Long, Product> findAll() {
        return map;
    }

    public Product update(Long id, Product product) {
        product.setId(id);
        map.put(id, product);
        return product;
    }

    public void delete(Long id) {
        map.remove(id);
    }
}
