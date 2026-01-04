package pl.edu.vistula.firstrestapi.product.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.firstrestapi.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestapi.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestapi.product.domain.Product;
import pl.edu.vistula.firstrestapi.product.repository.ProductRepository;
import pl.edu.vistula.firstrestapi.product.support.ProductMapper;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product product = mapper.toProduct(request);
        Product saved = repository.save(product);
        return mapper.toResponse(saved);
    }

    public ProductResponse getById(Long id) {
        Product product = repository.findById(id);
        return mapper.toResponse(product);
    }

    public List<ProductResponse> getAll() {
        return repository.findAll()
                .values()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = mapper.toProduct(request);
        Product updated = repository.update(id, product);
        return mapper.toResponse(updated);
    }

    public void delete(Long id) {
        repository.delete(id);
    }
}
